package com.zxm.demo.controller;

import com.zxm.demo.entity.Dish;
import com.zxm.demo.entity.SolarTerm;
import com.zxm.demo.service.SolarTermService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/solar-term")
@CrossOrigin // Enable CORS for Vue
public class SolarTermController {

    @Autowired
    private SolarTermService solarTermService;

    @GetMapping("/current")
    public Map<String, Object> getCurrent() {
        Map<String, Object> result = new HashMap<>();
        SolarTerm term = solarTermService.getCurrentSolarTerm();
        if (term != null) {
            result.put("code", 200);
            result.put("data", term);
            result.put("recommendations", solarTermService.getRecommendedDishes(term.getId()));
        } else {
            result.put("code", 404);
            result.put("msg", "未找到当前节气信息");
        }
        return result;
    }

    @GetMapping("/{id}/dishes")
    public Map<String, Object> getDishes(@PathVariable Integer id) {
        Map<String, Object> result = new HashMap<>();
        List<Dish> dishes = solarTermService.getRecommendedDishes(id);
        result.put("code", 200);
        result.put("data", dishes);
        return result;
    }
}
