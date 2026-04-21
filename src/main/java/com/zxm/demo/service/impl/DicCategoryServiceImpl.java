package com.zxm.demo.service.impl;

import com.zxm.demo.entity.DicCategory;
import com.zxm.demo.mapper.DicCategoryMapper;
import com.zxm.demo.service.DicCategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DicCategoryServiceImpl implements DicCategoryService {

    @Autowired
    private DicCategoryMapper dicCategoryMapper;

    @Override
    public int deleteByPrimaryKey(Integer id) {
        return dicCategoryMapper.deleteByPrimaryKey(id);
    }

    @Override
    public int insert(DicCategory record) {
        return dicCategoryMapper.insert(record);
    }

    @Override
    public int insertSelective(DicCategory record) {
        return dicCategoryMapper.insertSelective(record);
    }

    @Override
    public DicCategory selectByPrimaryKey(Integer id) {
        return dicCategoryMapper.selectByPrimaryKey(id);
    }

    @Override
    public int updateByPrimaryKeySelective(DicCategory record) {
        return dicCategoryMapper.updateByPrimaryKeySelective(record);
    }

    @Override
    public int updateByPrimaryKey(DicCategory record) {
        return dicCategoryMapper.updateByPrimaryKey(record);
    }

    @Override
    public List<DicCategory> selectAll() {
        return dicCategoryMapper.selectAll();
    }

    @Override
    public DicCategory findByCode(String code) {
        return dicCategoryMapper.findByCode(code);
    }
}
