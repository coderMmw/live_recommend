package com.zxm.demo.mapper;

import com.zxm.demo.entity.Dish;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface DishMapper {
    int deleteByPrimaryKey(Integer id);

    int insert(Dish record);

    int insertSelective(Dish record);

    Dish selectByPrimaryKey(Integer id);

    int updateByPrimaryKeySelective(Dish record);

    int updateByPrimaryKey(Dish record);

    List<Dish> selectAll();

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
    List<Dish> findByCategory(@Param("categoryCode") String categoryCode);
}
