package com.zxm.demo.entity;

import java.io.Serializable;
import java.util.Date;

/**
 * 菜品实体类
 */
public class Dish implements Serializable {
    private static final long serialVersionUID = 1L;

    private Integer id;
    private String name;
    private String mainIngredients;
    private String subIngredients;
    private String production;
    private String cookSkill;
    private String nutritionalEfficacy;
    private String healthTips;
    private String cookTips;
    private String cookExpand;
    private String story;
    private String category;
    private transient String categoryName;
    private Date createdAt;
    private Date updatedAt;

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getMainIngredients() { return mainIngredients; }
    public void setMainIngredients(String mainIngredients) { this.mainIngredients = mainIngredients; }
    public String getSubIngredients() { return subIngredients; }
    public void setSubIngredients(String subIngredients) { this.subIngredients = subIngredients; }
    public String getProduction() { return production; }
    public void setProduction(String production) { this.production = production; }
    public String getCookSkill() { return cookSkill; }
    public void setCookSkill(String cookSkill) { this.cookSkill = cookSkill; }
    public String getNutritionalEfficacy() { return nutritionalEfficacy; }
    public void setNutritionalEfficacy(String nutritionalEfficacy) { this.nutritionalEfficacy = nutritionalEfficacy; }
    public String getHealthTips() { return healthTips; }
    public void setHealthTips(String healthTips) { this.healthTips = healthTips; }
    public String getCookTips() { return cookTips; }
    public void setCookTips(String cookTips) { this.cookTips = cookTips; }
    public String getCookExpand() { return cookExpand; }
    public void setCookExpand(String cookExpand) { this.cookExpand = cookExpand; }
    public String getStory() { return story; }
    public void setStory(String story) { this.story = story; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public String getCategoryName() { return categoryName; }
    public void setCategoryName(String categoryName) { this.categoryName = categoryName; }
    public Date getCreatedAt() { return createdAt; }
    public void setCreatedAt(Date createdAt) { this.createdAt = createdAt; }
    public Date getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(Date updatedAt) { this.updatedAt = updatedAt; }
}
