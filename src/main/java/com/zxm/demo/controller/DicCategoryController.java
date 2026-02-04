package com.zxm.demo.controller;

import com.zxm.demo.entity.DicCategory;
import com.zxm.demo.service.DicCategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/dicCategory")
public class DicCategoryController {

    @Autowired
    private DicCategoryService dicCategoryService;

    @GetMapping("/{id}")
    public DicCategory getById(@PathVariable Integer id) {
        return dicCategoryService.selectByPrimaryKey(id);
    }

    @PostMapping
    public int create(@RequestBody DicCategory dicCategory) {
        return dicCategoryService.insertSelective(dicCategory);
    }

    @PutMapping
    public int update(@RequestBody DicCategory dicCategory) {
        return dicCategoryService.updateByPrimaryKeySelective(dicCategory);
    }

    @DeleteMapping("/{id}")
    public int delete(@PathVariable Integer id) {
        return dicCategoryService.deleteByPrimaryKey(id);
    }

    @GetMapping("/list")
    public List<DicCategory> list() {
        return dicCategoryService.selectAll();
    }
}
