package com.zxm.demo.entity;

import lombok.Data;

import java.io.Serializable;

/**
 * 字典分类实体类
 */
@Data
public class DicCategory implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * ID
     */
    private Integer id;

    /**
     * 名称
     */
    private String name;

    /**
     * 编码
     */
    private String code;

    /**
     * 是否有效 (1:有效)
     */
    private Integer isValid;

    /**
     * 父级编码
     */
    private String parent;
}
