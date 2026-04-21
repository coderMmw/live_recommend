package com.zxm.demo.controller;

import com.zxm.demo.entity.DicCategory;
import com.zxm.demo.service.DicCategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.stream.Collectors;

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

    /**
     * 获取分类树 - 烹饪知识树 (ID 1-113)
     */
    @GetMapping("/tree/knowledge")
    public Map<String, Object> getKnowledgeTree() {
        List<DicCategory> all = dicCategoryService.selectAll();
        List<DicCategory> knowledge = all.stream()
                .filter(c -> c.getId() <= 113)
                .collect(Collectors.toList());
        return buildTreeResponse(knowledge, "烹饪知识");
    }

    /**
     * 获取分类树 - 菜谱分类树 (ID 114+)
     */
    @GetMapping("/tree/recipe")
    public Map<String, Object> getRecipeTree() {
        List<DicCategory> all = dicCategoryService.selectAll();
        List<DicCategory> recipe = all.stream()
                .filter(c -> c.getId() >= 114)
                .collect(Collectors.toList());
        return buildTreeResponse(recipe, "菜谱分类");
    }

    /**
     * 获取所有分类树（包含两棵树）
     */
    @GetMapping("/tree/all")
    public Map<String, Object> getAllTrees() {
        List<DicCategory> all = dicCategoryService.selectAll();
        
        List<DicCategory> knowledge = all.stream()
                .filter(c -> c.getId() <= 113)
                .collect(Collectors.toList());
        
        List<DicCategory> recipe = all.stream()
                .filter(c -> c.getId() >= 114)
                .collect(Collectors.toList());
        
        Map<String, Object> result = new HashMap<>();
        result.put("code", 200);
        result.put("data", Map.of(
            "knowledge", buildTree(knowledge),
            "recipe", buildTree(recipe)
        ));
        return result;
    }

    /**
     * 根据code获取分类及其子分类
     */
    @GetMapping("/children/{code}")
    public Map<String, Object> getChildrenByCode(@PathVariable String code) {
        List<DicCategory> all = dicCategoryService.selectAll();
        List<DicCategory> children = all.stream()
                .filter(c -> code.equals(c.getParent()))
                .collect(Collectors.toList());
        
        Map<String, Object> result = new HashMap<>();
        result.put("code", 200);
        result.put("data", children);
        return result;
    }

    private Map<String, Object> buildTreeResponse(List<DicCategory> categories, String name) {
        Map<String, Object> result = new HashMap<>();
        result.put("code", 200);
        result.put("name", name);
        result.put("data", buildTree(categories));
        return result;
    }

    private List<Map<String, Object>> buildTree(List<DicCategory> categories) {
        // 找到根节点（parent为null或空字符串的）
        List<Map<String, Object>> roots = new ArrayList<>();
        
        for (DicCategory cat : categories) {
            if (cat.getParent() == null || cat.getParent().isEmpty()) {
                Map<String, Object> node = categoryToMap(cat);
                node.put("children", findChildren(cat.getCode(), categories));
                roots.add(node);
            }
        }
        
        return roots;
    }

    private List<Map<String, Object>> findChildren(String parentCode, List<DicCategory> categories) {
        List<Map<String, Object>> children = new ArrayList<>();
        
        for (DicCategory cat : categories) {
            if (parentCode.equals(cat.getParent())) {
                Map<String, Object> node = categoryToMap(cat);
                node.put("children", findChildren(cat.getCode(), categories));
                children.add(node);
            }
        }
        
        return children;
    }

    private Map<String, Object> categoryToMap(DicCategory cat) {
        Map<String, Object> map = new HashMap<>();
        map.put("id", cat.getId());
        map.put("name", cat.getName());
        map.put("code", cat.getCode());
        map.put("parent", cat.getParent());
        return map;
    }
}
