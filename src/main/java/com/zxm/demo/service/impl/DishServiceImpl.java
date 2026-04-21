package com.zxm.demo.service.impl;

import com.zxm.demo.entity.Dish;
import com.zxm.demo.mapper.DishMapper;
import com.zxm.demo.service.DishService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DishServiceImpl implements DishService {

    @Autowired
    private DishMapper dishMapper;

    @Override
    public List<Dish> searchByNameOrEfficacy(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return dishMapper.selectAll();
        }
        
        String processedKeyword = keyword.trim();
        
        // 简单的同义词映射处理
        if (processedKeyword.equals("西红柿")) {
            processedKeyword = "番茄";
        } else if (processedKeyword.equals("马铃薯")) {
            processedKeyword = "土豆";
        } else if (processedKeyword.equals("山芋") || processedKeyword.equals("地瓜")) {
            processedKeyword = "红薯";
        }
        
        return dishMapper.searchByNameOrEfficacy(processedKeyword);
    }

    @Override
    public List<Dish> findByCategory(String categoryCode) {
        if (categoryCode == null || categoryCode.trim().isEmpty()) {
            return List.of();
        }
        return dishMapper.findByCategory(categoryCode);
    }

    @Override
    public Dish selectByPrimaryKey(Integer id) {
        return dishMapper.selectByPrimaryKey(id);
    }
}
