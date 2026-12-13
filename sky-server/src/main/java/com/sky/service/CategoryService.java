package com.sky.service;

import com.sky.dto.CategoryDTO;
import com.sky.dto.CategoryPageQueryDTO;
import com.sky.result.PageResult;

/**
 * @author : yaosifan
 * @date : 2026/12/13 16:13
 * @description :
 */
public interface CategoryService {

    /**
     * 修改分类的接口
     * @param categoryDTO
     */
    void update(CategoryDTO categoryDTO);

    /**
     * 菜品分类页面查询
     * @param categoryPageQueryDTO
     * @return
     */
    PageResult pageQuery(CategoryPageQueryDTO categoryPageQueryDTO);

    /**
     * 菜品启用禁用
     * @param status
     * @param id
     */
    void startOrStop(Integer status, Long id);

    /**
     * 新增分类
     * @param categoryDTO
     */
    void save(CategoryDTO categoryDTO);
}
