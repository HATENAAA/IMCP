package com.hystu.springboot_.service;

import com.hystu.springboot_.entity.Factory;
import com.hystu.springboot_.entity.User;
import com.hystu.springboot_.mapper.UserMapper;
import com.hystu.springboot_.mapper.FactoryMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FactoryService {

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private FactoryMapper factoryMapper;

    public void registerFactoryAdmin(User user) {
        Factory factory = new Factory();
        factory.setFactoryName(user.getFactoryName());
        factory.setFactoryDescription(user.getFactoryDescription());
        factory.setContactEmail(user.getContactEmail());
        addFactory(factory);

        // 确保在保存 factory 之后可以获取到 factory 的 ID
        user.setRole("factoryAdmin");
        userMapper.insert(user);
    }

    public List<Factory> getAllFactories() {
        return factoryMapper.findAllFactories();
    }

    public Factory getFactoryById(Long id) {
        return factoryMapper.findFactoryById(id);
    }

    public void addFactory(Factory factory) {
        factoryMapper.insertFactory(factory);
    }

    public void updateFactory(Factory factory) {
        factoryMapper.updateFactory(factory);
    }

    public void deleteFactory(Long id) {
        factoryMapper.deleteFactory(id);
    }

    public Factory getFactoryByFactoryName(String factoryName) {
        return factoryMapper.getFactoryByFactoryName(factoryName);
    }
}
