package com.hystu.springboot_.service;

import com.hystu.springboot_.mapper.UserMapper;
import com.hystu.springboot_.entity.Factory;
import com.hystu.springboot_.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private FactoryService factoryService; // 注入 FactoryService

    public boolean existsByUsername(String username) {
        return userMapper.existsByUsername(username) > 0;
    }

    public void register(User user) {
        userMapper.insert(user);
    }

    public User login(String username, String password) {
        return userMapper.findByUsernameAndPassword(username, password);
    }

    public void registerFactoryAdmin(User User) {
        User user = new User();
        Factory factory = new Factory();
        user.setUsername(User.getUsername());
        user.setPassword(User.getPassword());
        user.setRole("factoryAdmin");
        user.setFactoryName(User.getFactoryName());
        user.setFactoryDescription(User.getFactoryDescription());
        user.setContactEmail(User.getContactEmail());
        user.setRealName(User.getRealName());
        factory.setFactoryName(user.getFactoryName());
        factory.setFactoryDescription(user.getFactoryDescription());
        factory.setContactEmail(user.getContactEmail());
        // Add the factory to the database

        factoryService.addFactory(factory);
        
        // Insert the user into the database
        userMapper.insert(user);
    }

    public void registerSuperAdmin(User User) {
        User user = new User();
        user.setUsername(User.getUsername());
        user.setPassword(User.getPassword());
        user.setRole("superAdmin");
        user.setContactEmail(User.getContactEmail());
        user.setRealName(User.getRealName());
        user.setContactEmail(User.getContactEmail());
        user.setRealName(User.getRealName());
        userMapper.insert(user);
    }

    public void registerDistributor(User User) {
        User user = new User();
        user.setUsername(User.getUsername());
        user.setPassword(User.getPassword());
        user.setRole("distributor");
        userMapper.insert(user);
    }
    
    public List<User> getAllUsers() {
        List<User> all = userMapper.findAll();
        return all;
    }

    public User getUserByUsername(String username) {
        return userMapper.findByUsername(username);
    }
}
