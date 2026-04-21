package com.zxm.demo.service;

import com.zxm.demo.entity.Dish;

import java.util.List;

public interface DishService {
    /**
     * 根据菜名或功效进行模糊搜索
     * @param keyword 搜索关键词
     * @return 匹配的菜谱列表
     */
    List<Dish> searchByNameOrEfficacy(String keyword);

    /**
     * 根据分类code查询菜谱
     * @param categoryCode 分类code
     * @return 菜谱列表
     */
    List<Dish> findByCategory(String categoryCode);

    /**
     * 根据ID查询菜谱
     * @param id 菜谱ID
     * @return 菜谱详情
     */
    Dish selectByPrimaryKey(Integer id);
}
