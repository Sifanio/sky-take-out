package com.sky.controller.admin;

import com.sky.dto.CategoryDTO;
import com.sky.result.Result;
import com.sky.service.CategoryService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author : yaosifan
 * @date : 2026/12/13 16:11
 * @description :
 */
@RestController
@RequestMapping("/admin/category")
@Api(tags = "分类相关接口")
@Slf4j
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    /**
     * 修改分类的接口
     * @param categoryDTO
     * @return
     */
    @PutMapping
    @ApiOperation(value = "修改分类接口")
    public Result update(@RequestBody CategoryDTO categoryDTO){
        log.info("修改的分类接口为:{}",categoryDTO);
        categoryService.update(categoryDTO);
        return Result.success();
    }
}
