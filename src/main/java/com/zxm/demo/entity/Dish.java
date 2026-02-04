package com.zxm.demo.entity;

import lombok.Data;
import java.io.Serializable;
import java.util.Date;

/**
 * 菜品实体类
 */
@Data
public class Dish implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * ID
     */
    private Integer id;

    /**
     * 菜品类型
     */
    private String dishType;

    /**
     * 菜名
     */
    private String name;

    /**
     * 主料
     */
    private String mainIngredients;

    /**
     * 配料
     */
    private String subIngredients;

    /**
     * 制作方法
     */
    private String production;

    /**
     * 烹饪技巧
     */
    private String cookSkill;

    /**
     * 营养功效
     */
    private String nutritionalEfficacy;

    /**
     * 健康贴士
     */
    private String healthTips;

    /**
     * 巧手妙招
     */
    private String cookTips;

    /**
     * 举一反三
     */
    private String cookExpand;

    /**
     * 典食趣话
     */
    private String story;

    /**
     * 分类
     */
    private String category;

    /**
     * 创建时间
     */
    private Date createdAt;

    /**
     * 更新时间
     */
    private Date updatedAt;
}
