package com.sky.service.impl;

import com.sky.dto.DishDTO;
import com.sky.entity.Dish;
import com.sky.entity.DishFlavor;
import com.sky.mapper.DishFlavorMapper;
import com.sky.mapper.DishMapper;
import com.sky.service.DishService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * @author : yaosifan
 * @date : 2026/12/15 14:30
 * @description :
 */
@Service
@Slf4j
public class DishServiceImpl implements DishService {

    @Autowired
    private DishMapper dishMapper;

    @Autowired
    private DishFlavorMapper dishFlavorMapper;
    /**
     * 新增菜品和对应口味
     * @param dishDTO
     */
    @Transactional  //菜品表和口味表两张表同时写入，必须保证原子性：要么都成功，要么都回滚
    @Override
    public void saveWithFlavor(DishDTO dishDTO) {

        Dish dish = new Dish();
        //属性拷贝
        BeanUtils.copyProperties(dishDTO, dish);
        //菜品表插入数据，插入一条数据（insert后主键已回填到dish.id）
        dishMapper.insert(dish);

        List<DishFlavor> flavors = dishDTO.getFlavors();

        if(flavors != null && flavors.size() > 0) {
            //给每条口味设置所属菜品的id（useGeneratedKeys回填的主键，在这里用上）
            flavors.forEach(dishFlavor -> dishFlavor.setDishId(dish.getId()));
            //向口味表批量插入n条数据
            dishFlavorMapper.insertBatch(flavors);
        }
    }
}
