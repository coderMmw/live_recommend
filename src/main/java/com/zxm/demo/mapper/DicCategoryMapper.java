package com.zxm.demo.mapper;

import com.zxm.demo.entity.DicCategory;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface DicCategoryMapper {
    int deleteByPrimaryKey(Integer id);

    int insert(DicCategory record);

    int insertSelective(DicCategory record);

    DicCategory selectByPrimaryKey(Integer id);

    int updateByPrimaryKeySelective(DicCategory record);

    int updateByPrimaryKey(DicCategory record);

    List<DicCategory> selectAll();

    DicCategory findByCode(String code);
}
