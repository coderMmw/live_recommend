package com.zxm.demo.service.impl;

import com.zxm.demo.entity.CookingEncyclopedia;
import com.zxm.demo.mapper.CookingEncyclopediaMapper;
import com.zxm.demo.service.CookingEncyclopediaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CookingEncyclopediaServiceImpl implements CookingEncyclopediaService {

    @Autowired
    private CookingEncyclopediaMapper cookingEncyclopediaMapper;

    @Override
    public CookingEncyclopedia getById(Integer id) {
        return cookingEncyclopediaMapper.findById(id);
    }

    @Override
    public List<CookingEncyclopedia> getByCategoryCode(String categoryCode) {
        return cookingEncyclopediaMapper.findByCategoryCode(categoryCode);
    }

    @Override
    public List<CookingEncyclopedia> getAll() {
        return cookingEncyclopediaMapper.findAll();
    }

    @Override
    public void save(CookingEncyclopedia encyclopedia) {
        cookingEncyclopediaMapper.insert(encyclopedia);
    }
}
