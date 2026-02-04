package com.zxm.demo.service.impl;

import com.zxm.demo.entity.Dish;
import com.zxm.demo.entity.SolarTerm;
import com.zxm.demo.mapper.SolarTermDishMapper;
import com.zxm.demo.mapper.SolarTermMapper;
import com.zxm.demo.service.SolarTermService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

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
        return solarTermDishMapper.selectDishesByTermId(termId);
    }
}
