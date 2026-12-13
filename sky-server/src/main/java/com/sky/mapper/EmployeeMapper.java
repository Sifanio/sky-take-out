package com.sky.mapper;

import com.github.pagehelper.Page;
import com.sky.dto.EmployeePageQueryDTO;
import com.sky.entity.Employee;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

@Mapper
public interface EmployeeMapper {

    /**
     * 根据用户名查询员工
     * @param username
     * @return
     */
    @Select("select * from employee where username = #{username}")
    Employee getByUsername(String username);

    /**
     * 插入员工数据
     * @param employee
     */
    @Insert("insert into employee(name, username, password, phone, sex, id_number, create_time, update_time, create_user, update_user) " +
            "values " +
            "(#{name}, #{username}, #{password}, #{phone}, #{sex}, #{idNumber}, #{createTime}, #{updateTime}, #{createUser}, #{updateUser})")
    void insert(Employee employee);

    /**
     * 分页查询的方法，使用映射文件
     * @param employeePageQueryDTO
     * @return
     */
    Page<Employee> pageQuery(EmployeePageQueryDTO employeePageQueryDTO);

    /**
     * 根据主键修改状态
     * @param employee
     */
    void update(Employee employee);

    /**
     * 根据id主键来查询员工信息
     * @param id
     * @return
     */
    @Select("select * from employee where id = #{id}")
    Employee selectById(Long id);

    /**
     * 根据id修改员工的数据
     * @param employee
     */
    @Update("<script>" +
            "update employee" +
            "<set>" +
            "<if test='name != null'>name = #{name},</if>" +
            "<if test='username != null'>username = #{username},</if>" +
            "<if test='phone != null'>phone = #{phone},</if>" +
            "<if test='sex != null'>sex = #{sex},</if>" +
            "<if test='idNumber != null'>id_number = #{idNumber},</if>" +
            "<if test='updateTime != null'>update_time = #{updateTime},</if>" +
            "<if test='updateUser != null'>update_user = #{updateUser},</if>" +
            "</set>" +
            "where id = #{id}" +
            "</script>")
    void updateById(Employee employee);
}
