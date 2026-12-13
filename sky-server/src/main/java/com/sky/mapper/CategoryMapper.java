package com.sky.mapper;

import com.github.pagehelper.Page;
import com.sky.dto.CategoryPageQueryDTO;
import com.sky.entity.Category;
import org.apache.ibatis.annotations.Mapper;

/**
 * @author : yaosifan
 * @date : 2026/12/13 16:27
 * @description :
 */
@Mapper
public interface CategoryMapper {

    /**
     * 修改分类
     * @param category
     */

    void update(Category category);

    /**
     * 菜品分页查询
     * @param categoryPageQueryDTO
     * @return
     */
    Page<Category> pageQuery(CategoryPageQueryDTO categoryPageQueryDTO);
}
