package com.zxm.demo.controller;

import com.zxm.demo.entity.CookingEncyclopedia;
import com.zxm.demo.service.CookingEncyclopediaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/knowledge")
public class CookingKnowledgeController {

    @Autowired
    private CookingEncyclopediaService cookingEncyclopediaService;

    @GetMapping("/{id}")
    public Map<String, Object> getById(@PathVariable Integer id) {
        return success(cookingEncyclopediaService.getById(id));
    }

    @GetMapping("/category/{categoryId}")
    public Map<String, Object> getByCategoryId(@PathVariable String categoryId) {
        return success(cookingEncyclopediaService.getByCategoryCode(categoryId));
    }

    @GetMapping("/list")
    public Map<String, Object> getAll() {
        return success(cookingEncyclopediaService.getAll());
    }

    private Map<String, Object> success(Object data) {
        Map<String, Object> res = new HashMap<>();
        res.put("code", 200);
        res.put("data", data);
        return res;
    }
}
