package com.zxm.demo.mapper;

import com.zxm.demo.entity.SolarTerm;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface SolarTermMapper {
    SolarTerm selectByPrimaryKey(Integer id);
    List<SolarTerm> selectAll();
    SolarTerm selectByDate(@Param("dateStr") String dateStr); // dateStr format: MM-DD
}
