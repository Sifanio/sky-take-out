package com.sky.mapper;

import com.sky.annotation.AutoFill;
import com.sky.entity.Dish;
import com.sky.enumeration.OperationType;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

/**
 * @author : yaosifan
 * @date : 2026/12/15 16:36
 * @description :
 */
@Mapper
public interface DishMapper {

    /**
     * 新增菜品
     * @param dish
     */
    @AutoFill(value = OperationType.INSERT) //公共字段，aop处理
    void insert(Dish dish);

    /**
     * 统计某个分类下的菜品数量（删除分类前校验用）
     * @param categoryId
     * @return
     */
    @Select("select count(*) from dish where category_id = #{categoryId}")
    Integer countByCategoryId(Long categoryId);

    /**
     * 统计某个分类下指定状态的菜品数量（禁用分类前校验用）
     * @param categoryId
     * @param status
     * @return
     */
    @Select("select count(*) from dish where category_id = #{categoryId} and status = #{status}")
    Integer countByCategoryIdAndStatus(@Param("categoryId") Long categoryId, @Param("status") Integer status);
}
