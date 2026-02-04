package com.zxm.demo.entity;

import lombok.Data;
import java.io.Serializable;

/**
 * 节气-菜谱关联实体类
 */
@Data
public class SolarTermDish implements Serializable {
    private static final long serialVersionUID = 1L;

    private Integer id;
    private Integer termId;
    private Integer dishId;
    private Integer suitabilityScore;
    private String reason;
}
