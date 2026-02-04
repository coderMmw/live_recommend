package com.zxm.demo.mapper;

import com.zxm.demo.entity.Dish;
import com.zxm.demo.entity.SolarTermDish;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface SolarTermDishMapper {
    List<Dish> selectDishesByTermId(@Param("termId") Integer termId, @Param("limit") Integer limit);
}
