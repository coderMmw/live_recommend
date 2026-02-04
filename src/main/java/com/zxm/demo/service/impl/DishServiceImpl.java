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
    public int deleteByPrimaryKey(Integer id) {
        return dishMapper.deleteByPrimaryKey(id);
    }

    @Override
    public int insert(Dish record) {
        return dishMapper.insert(record);
    }

    @Override
    public int insertSelective(Dish record) {
        return dishMapper.insertSelective(record);
    }

    @Override
    public Dish selectByPrimaryKey(Integer id) {
        return dishMapper.selectByPrimaryKey(id);
    }

    @Override
    public int updateByPrimaryKeySelective(Dish record) {
        return dishMapper.updateByPrimaryKeySelective(record);
    }

    @Override
    public int updateByPrimaryKey(Dish record) {
        return dishMapper.updateByPrimaryKey(record);
    }

    @Override
    public List<Dish> selectAll() {
        return dishMapper.selectAll();
    }
}
