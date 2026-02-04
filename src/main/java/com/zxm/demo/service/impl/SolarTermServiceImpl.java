package com.zxm.demo.service.impl;

import com.zxm.demo.entity.Dish;
import com.zxm.demo.entity.SolarTerm;
import com.zxm.demo.mapper.SolarTermDishMapper;
import com.zxm.demo.mapper.SolarTermMapper;
import com.zxm.demo.service.SolarTermService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class SolarTermServiceImpl implements SolarTermService {

    @Autowired
    private SolarTermMapper solarTermMapper;

    @Autowired
    private SolarTermDishMapper solarTermDishMapper;

    @Override
    public SolarTerm getCurrentSolarTerm() {
        String dateStr = new SimpleDateFormat("MM-dd").format(new Date());
        return solarTermMapper.selectByDate(dateStr);
    }

    @Override
    public List<Dish> getRecommendedDishes(Integer termId) {
        List<Dish> allMatches = solarTermDishMapper.selectDishesByTermId(termId, 100); // Fetch more to allow grouping
        
        // Group by dishType or category for diversity
        // Let's group by dishType first (热菜, 凉菜, 汤羹, etc.)
        Map<String, List<Dish>> grouped = allMatches.stream()
                .collect(Collectors.groupingBy(d -> d.getDishType() != null ? d.getDishType() : "其他"));
        
        List<Dish> diverseRecommendations = new ArrayList<>();
        int limitPerType = 3;
        
        // Pick top N from each group to ensure variety
        grouped.forEach((type, list) -> {
            diverseRecommendations.addAll(list.stream()
                    .limit(limitPerType)
                    .collect(Collectors.toList()));
        });
        
        return diverseRecommendations;
    }
}
