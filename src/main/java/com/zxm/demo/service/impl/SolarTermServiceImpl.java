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
        List<SolarTerm> allTerms = solarTermMapper.selectAll();
        if (allTerms == null || allTerms.isEmpty()) {
            return null;
        }

        // 按开始日期排序
        allTerms.sort(Comparator.comparing(SolarTerm::getSolarStartDate));

        SolarTerm current = null;
        for (SolarTerm term : allTerms) {
            if (dateStr.compareTo(term.getSolarStartDate()) >= 0) {
                current = term;
            } else {
                // 因为已经排序，一旦发现开始日期大于当前日期，说明前一个就是当前所属节气
                break;
            }
        }

        // 如果没找到（例如在1月初，第一个节气开始之前），则取上一年的最后一个节气
        if (current == null) {
            current = allTerms.get(allTerms.size() - 1);
        }

        return current;
    }

    @Override
    public List<Dish> getRecommendedDishes(Integer termId) {
        List<Dish> allMatches = solarTermDishMapper.selectDishesByTermId(termId, 100); // Fetch more to allow grouping
        
        // Group by category prefix for diversity
        Map<String, List<Dish>> grouped = allMatches.stream()
                .collect(Collectors.groupingBy(d -> {
                    String cat = d.getCategory();
                    if (cat != null && cat.length() >= 2) {
                        return cat.substring(0, 2);
                    }
                    return "other";
                }));
        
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
