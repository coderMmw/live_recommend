package com.zxm.demo.controller;

import com.zxm.demo.entity.Users;
import com.zxm.demo.service.UsersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/users")
@CrossOrigin
public class UsersController {

    @Autowired
    private UsersService usersService;

    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody Map<String, String> body) {
        String username = body.get("username");
        String password = body.get("password");
        
        Map<String, Object> result = new HashMap<>();
        Users user = usersService.login(username, password);
        if (user != null) {
            result.put("code", 200);
            result.put("data", user);
            result.put("msg", "登录成功");
        } else {
            result.put("code", 401);
            result.put("msg", "用户名或密码错误");
        }
        return result;
    }

    @PostMapping("/register")
    public Map<String, Object> register(@RequestBody Users users) {
        Map<String, Object> result = new HashMap<>();
        int status = usersService.register(users);
        if (status > 0) {
            result.put("code", 200);
            result.put("data", users);
            result.put("msg", "注册成功");
        } else if (status == -1) {
            result.put("code", 400);
            result.put("msg", "用户名已存在");
        } else {
            result.put("code", 500);
            result.put("msg", "注册失败");
        }
        return result;
    }

    @GetMapping("/list")
    public List<Users> list() {
        return usersService.selectAll();
    }
}
