package com.hystu.springboot_.service;

import com.hystu.springboot_.mapper.UserMapper;
import com.hystu.springboot_.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * @author HATENA
 */ // UserServiceImpl.java
@Service
public class UserServiceImpl extends UserService {
    @Autowired
    private UserMapper userMapper;

    @Override
    public void register(User user) {
        userMapper.insert(user);
    }

    @Override
    public User login(String username, String password) {
        return userMapper.findByUsernameAndPassword(username, password);

            }
        }
