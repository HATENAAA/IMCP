package com.hystu.springboot_.service;

import com.hystu.springboot_.entity.User;
import com.hystu.springboot_.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserMapper userMapper;

    @Autowired
    public AuthService(UserMapper userMapper) {
        this.userMapper = userMapper;
    }

    public User login(String username, String password) {
        // 根据用户名查询用户信息
        User user = userMapper.findByUsername(username);

        // 检查用户是否存在且密码匹配
        if (user != null && user.getPassword().equals(password)) {
            return user;
        }

        return null;
    }
}
