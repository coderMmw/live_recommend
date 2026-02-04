package com.zxm.demo.controller;

import com.zxm.demo.entity.Dish;
import com.zxm.demo.service.DishService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/dish")
public class DishController {

    @Autowired
    private DishService dishService;

    @GetMapping("/{id}")
    public Dish getById(@PathVariable Integer id) {
        return dishService.selectByPrimaryKey(id);
    }

    @PostMapping
    public int create(@RequestBody Dish dish) {
        return dishService.insertSelective(dish);
    }

    @PutMapping
    public int update(@RequestBody Dish dish) {
        return dishService.updateByPrimaryKeySelective(dish);
    }

    @DeleteMapping("/{id}")
    public int delete(@PathVariable Integer id) {
        return dishService.deleteByPrimaryKey(id);
    }

    @GetMapping("/list")
    public List<Dish> list() {
        return dishService.selectAll();
    }
}
