package com.zxm.demo.mapper;

import com.zxm.demo.entity.CookingEncyclopedia;
import org.apache.ibatis.annotations.*;
import java.util.List;

@Mapper
public interface CookingEncyclopediaMapper {
    @Select("SELECT * FROM cooking_encyclopedia WHERE id = #{id}")
    CookingEncyclopedia findById(Integer id);

    @Select("SELECT * FROM cooking_encyclopedia WHERE category_code LIKE CONCAT(#{categoryCode}, '%')")
    List<CookingEncyclopedia> findByCategoryCode(String categoryCode);

    @Select("SELECT * FROM cooking_encyclopedia")
    List<CookingEncyclopedia> findAll();

    @Insert("INSERT INTO cooking_encyclopedia(title, category_code, knowledge_type, summary, content, key_points, source_page, tags) " +
            "VALUES(#{title}, #{categoryCode}, #{knowledgeType}, #{summary}, #{content}, #{keyPoints}, #{sourcePage}, #{tags})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(CookingEncyclopedia encyclopedia);
}
