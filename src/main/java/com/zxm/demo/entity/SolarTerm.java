package com.zxm.demo.entity;

import lombok.Data;
import java.io.Serializable;

/**
 * 节气百科实体类
 */
@Data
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
}
