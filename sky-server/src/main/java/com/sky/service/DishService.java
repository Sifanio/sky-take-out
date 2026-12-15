package com.sky.service;

import com.sky.dto.DishDTO;

/**
 * @author : yaosifan
 * @date : 2026/12/15 14:30
 * @description :
 */
public interface DishService {

    /**
     * 新增菜品和对应口味
     * @param dishDTO
     */
    void saveWithFlavor(DishDTO dishDTO);
}
