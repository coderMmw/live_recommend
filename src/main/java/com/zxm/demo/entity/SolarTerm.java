package com.zxm.demo.entity;

import java.io.Serializable;

/**
 * 节气百科实体类
 */
public class SolarTerm implements Serializable {
    private static final long serialVersionUID = 1L;

    private Integer id;
    private String name;
    private String termSeason;
    private String healthTip;
    private String dietarySuggestion;
    private String recommendedIngredients;
    private String solarStartDate;
    private String solarEndDate;

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getTermSeason() { return termSeason; }
    public void setTermSeason(String termSeason) { this.termSeason = termSeason; }
    public String getHealthTip() { return healthTip; }
    public void setHealthTip(String healthTip) { this.healthTip = healthTip; }
    public String getDietarySuggestion() { return dietarySuggestion; }
    public void setDietarySuggestion(String dietarySuggestion) { this.dietarySuggestion = dietarySuggestion; }
    public String getRecommendedIngredients() { return recommendedIngredients; }
    public void setRecommendedIngredients(String recommendedIngredients) { this.recommendedIngredients = recommendedIngredients; }
    public String getSolarStartDate() { return solarStartDate; }
    public void setSolarStartDate(String solarStartDate) { this.solarStartDate = solarStartDate; }
    public String getSolarEndDate() { return solarEndDate; }
    public void setSolarEndDate(String solarEndDate) { this.solarEndDate = solarEndDate; }
}
