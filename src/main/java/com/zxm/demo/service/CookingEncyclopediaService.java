package com.zxm.demo.service;

import com.zxm.demo.entity.CookingEncyclopedia;
import java.util.List;

public interface CookingEncyclopediaService {
    CookingEncyclopedia getById(Integer id);
    List<CookingEncyclopedia> getByCategoryCode(String categoryCode);
    List<CookingEncyclopedia> getAll();
    void save(CookingEncyclopedia encyclopedia);
}
