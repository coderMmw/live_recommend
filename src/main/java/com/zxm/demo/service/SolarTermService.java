package com.zxm.demo.service;

import com.zxm.demo.entity.Dish;
import com.zxm.demo.entity.SolarTerm;
import java.util.List;

public interface SolarTermService {
    SolarTerm getCurrentSolarTerm();
    List<Dish> getRecommendedDishes(Integer termId);
}
