package com.zxm.demo.controller;

import com.zxm.demo.entity.Dish;
import com.zxm.demo.entity.DicCategory;
import com.zxm.demo.service.DishService;
import com.zxm.demo.service.DicCategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/dish")
public class DishController {

    @Autowired
    private DishService dishService;

    @Autowired
    private DicCategoryService dicCategoryService;

    @GetMapping("/search")
    public Map<String, Object> searchDishes(@RequestParam(required = false) String keyword) {
        Map<String, Object> result = new HashMap<>();
        try {
            List<Dish> dishes = dishService.searchByNameOrEfficacy(keyword);
            // 为每个菜谱添加分类名称
            enrichDishesWithCategoryName(dishes);
            result.put("code", 200);
            result.put("data", dishes);
            result.put("msg", "查询成功");
        } catch (Exception e) {
            result.put("code", 500);
            result.put("msg", "查询失败: " + e.getMessage());
        }
        return result;
    }

    /**
     * 按分类code查询菜谱
     */
    @GetMapping("/byCategory/{code}")
    public Map<String, Object> getDishesByCategory(@PathVariable String code) {
        Map<String, Object> result = new HashMap<>();
        try {
            List<Dish> dishes = dishService.findByCategory(code);
            enrichDishesWithCategoryName(dishes);
            result.put("code", 200);
            result.put("data", dishes);
            result.put("msg", "查询成功");
        } catch (Exception e) {
            result.put("code", 500);
            result.put("msg", "查询失败: " + e.getMessage());
        }
        return result;
    }

    /**
     * 获取菜谱详情
     */
    @GetMapping("/{id}")
    public Map<String, Object> getDishById(@PathVariable Integer id) {
        Map<String, Object> result = new HashMap<>();
        try {
            Dish dish = dishService.selectByPrimaryKey(id);
            if (dish != null) {
                // 获取分类名称
                DicCategory category = dicCategoryService.findByCode(dish.getCategory());
                if (category != null) {
                    dish.setCategoryName(category.getName());
                }
                result.put("code", 200);
                result.put("data", dish);
            } else {
                result.put("code", 404);
                result.put("msg", "菜谱不存在");
            }
        } catch (Exception e) {
            result.put("code", 500);
            result.put("msg", "查询失败: " + e.getMessage());
        }
        return result;
    }

    /**
     * 为菜谱列表添加分类名称
     */
    private void enrichDishesWithCategoryName(List<Dish> dishes) {
        if (dishes == null || dishes.isEmpty()) return;
        
        // 获取所有分类
        List<DicCategory> categories = dicCategoryService.selectAll();
        Map<String, String> codeToName = new HashMap<>();
        for (DicCategory cat : categories) {
            codeToName.put(cat.getCode(), cat.getName());
        }
        
        // 为每个菜谱设置分类名称
        for (Dish dish : dishes) {
            if (dish.getCategory() != null) {
                String name = codeToName.get(dish.getCategory());
                dish.setCategoryName(name != null ? name : dish.getCategory());
            }
        }
    }
}
