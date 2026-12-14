package com.sky.aspect;

import com.sky.annotation.AutoFill;
import com.sky.constant.AutoFillConstant;
import com.sky.context.BaseContext;
import com.sky.enumeration.OperationType;
import com.sky.exception.BaseException;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;

import java.lang.reflect.Method;
import java.time.LocalDateTime;

/**
 * 自定义切面类，实现公共字段自动填充处理逻辑
 * <p>
 * 拦截所有标注了 @AutoFill 注解的 Mapper 方法，在方法执行前，
 * 通过反射为参数实体对象的公共字段（创建/修改时间、创建/修改人）统一赋值
 *
 * @author : yaosifan
 */
@Aspect   // 声明这是一个切面类，AOP 会识别它
@Component // 交给Spring容器管理，成为Bean才能生效
@Slf4j
public class AutoFillAspect {

    /**
     * 切入点：拦截所有标注了@AutoFill注解的方法
     */
    @Pointcut("@annotation(com.sky.annotation.AutoFill)")
    public void autoFillPointCut() {
    }

    /**
     * 前置通知：在目标方法（insert/update）执行之前，为公共字段赋值
     * 用前置通知是因为：赋值必须在SQL执行之前完成，否则数据进库时字段还是空的
     */
    @Before("autoFillPointCut()")
    public void autoFill(JoinPoint joinPoint) {
        log.info("开始进行公共字段自动填充...");

        //==================== 1.获取当前被拦截方法的数据库操作类型 ====================
        //方法签名对象（底层利用了反射技术，能拿到方法的全部信息）
        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        //拿到方法上的@AutoFill注解对象
        AutoFill autoFill = signature.getMethod().getAnnotation(AutoFill.class);
        //获得注解中定义的数据库操作类型（INSERT / UPDATE）
        OperationType operationType = autoFill.value();

        //==================== 2.获取当前被拦截方法的参数——实体对象 ====================
        Object[] args = joinPoint.getArgs();
        if (args == null || args.length == 0) {
            //没有参数，无需填充
            return;
        }

        //约定：实体对象作为方法的第一个参数传入（insert(Employee)、update(Employee)都符合）
        Object entity = args[0];

        //==================== 3.准备填充的数据 ====================
        //当前时间
        LocalDateTime now = LocalDateTime.now();
        //当前登录用户的id（由JWT拦截器解析token后存入ThreadLocal，这里直接取）
        Long currentId = BaseContext.getCurrentId();

        //==================== 4.根据操作类型，通过反射为对应属性赋值 ====================
        if (operationType == OperationType.INSERT) {
            //插入操作：为4个公共字段赋值
            try {
                //获取实体类的4个setter方法（方法名从常量类获取，避免硬编码写错）
                Method setCreateTime = entity.getClass().getDeclaredMethod(AutoFillConstant.SET_CREATE_TIME, LocalDateTime.class);
                Method setCreateUser = entity.getClass().getDeclaredMethod(AutoFillConstant.SET_CREATE_USER, Long.class);
                Method setUpdateTime = entity.getClass().getDeclaredMethod(AutoFillConstant.SET_UPDATE_TIME, LocalDateTime.class);
                Method setUpdateUser = entity.getClass().getDeclaredMethod(AutoFillConstant.SET_UPDATE_USER, Long.class);

                //通过反射调用目标对象的setter方法完成赋值
                setCreateTime.invoke(entity, now);
                setCreateUser.invoke(entity, currentId);
                setUpdateTime.invoke(entity, now);
                setUpdateUser.invoke(entity, currentId);
            } catch (Exception e) {
                //反射出错时包装成业务异常抛出，避免问题被吞掉难以排查
                throw new BaseException("公共字段自动填充失败：" + e.getMessage());
            }
        } else if (operationType == OperationType.UPDATE) {
            //修改操作：只为2个公共字段赋值（创建时间和创建人不允许修改）
            try {
                Method setUpdateTime = entity.getClass().getDeclaredMethod(AutoFillConstant.SET_UPDATE_TIME, LocalDateTime.class);
                Method setUpdateUser = entity.getClass().getDeclaredMethod(AutoFillConstant.SET_UPDATE_USER, Long.class);

                setUpdateTime.invoke(entity, now);
                setUpdateUser.invoke(entity, currentId);
            } catch (Exception e) {
                throw new BaseException("公共字段自动填充失败：" + e.getMessage());
            }
        }
    }
}
