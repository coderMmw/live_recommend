package com.zxm.demo.entity;

import java.io.Serializable;

/**
 * 字典分类实体类
 */
public class DicCategory implements Serializable {
    private static final long serialVersionUID = 1L;

    private Integer id;
    private String name;
    private String code;
    private Integer isValid;
    private String parent;

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    public Integer getIsValid() { return isValid; }
    public void setIsValid(Integer isValid) { this.isValid = isValid; }
    public String getParent() { return parent; }
    public void setParent(String parent) { this.parent = parent; }
}
