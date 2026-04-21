package com.zxm.demo.entity;

import java.io.Serializable;

/**
 * 节气-菜谱关联实体类
 */
public class SolarTermDish implements Serializable {
    private static final long serialVersionUID = 1L;

    private Integer id;
    private Integer termId;
    private Integer dishId;
    private Integer suitabilityScore;
    private String reason;

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public Integer getTermId() { return termId; }
    public void setTermId(Integer termId) { this.termId = termId; }
    public Integer getDishId() { return dishId; }
    public void setDishId(Integer dishId) { this.dishId = dishId; }
    public Integer getSuitabilityScore() { return suitabilityScore; }
    public void setSuitabilityScore(Integer suitabilityScore) { this.suitabilityScore = suitabilityScore; }
    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }
}
