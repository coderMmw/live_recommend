package com.zxm.demo.service;

import com.zxm.demo.entity.Users;

import java.util.List;

public interface UsersService {
    int deleteByPrimaryKey(Integer id);

    int insert(Users record);

    int insertSelective(Users record);

    Users selectByPrimaryKey(Integer id);

    int updateByPrimaryKeySelective(Users record);

    int updateByPrimaryKey(Users record);

    List<Users> selectAll();

    Users login(String username, String password);

    int register(Users user);
}
