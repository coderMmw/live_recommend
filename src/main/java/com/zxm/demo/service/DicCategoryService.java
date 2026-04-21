package com.zxm.demo.service;

import com.zxm.demo.entity.DicCategory;

import java.util.List;

public interface DicCategoryService {
    int deleteByPrimaryKey(Integer id);

    int insert(DicCategory record);

    int insertSelective(DicCategory record);

    DicCategory selectByPrimaryKey(Integer id);

    int updateByPrimaryKeySelective(DicCategory record);

    int updateByPrimaryKey(DicCategory record);

    List<DicCategory> selectAll();

    DicCategory findByCode(String code);
}
