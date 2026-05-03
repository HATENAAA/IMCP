package com.hystu.springboot_.controller;

import com.hystu.springboot_.entity.Factory;
import com.hystu.springboot_.entity.User;
import com.hystu.springboot_.service.FactoryService;
import com.hystu.springboot_.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:8081")
@RequestMapping("/factories")
public class FactoryController {

    @Autowired
    private UserService userService;

    @Autowired
    private FactoryService factoryService;

    @GetMapping
    public List<Factory> getAllFactories() {
        return factoryService.getAllFactories();
    }

    @GetMapping("/{id}")
    public Factory getFactoryById(@PathVariable Long id) {
        return factoryService.getFactoryById(id);
    }

    @PostMapping
    public void addFactory(@RequestBody Factory factory) {
        factoryService.addFactory(factory);
    }

    @PutMapping("/{id}")
    public void updateFactory(@PathVariable Long id, @RequestBody Factory factory) {
        factory.setId(id);
        factoryService.updateFactory(factory);
    }

    @DeleteMapping("/{id}")
    public void deleteFactory(@PathVariable Long id) {
        factoryService.deleteFactory(id);
    }


    @GetMapping("/{username}")
    public ResponseEntity<Factory> getFactoryByUser(@PathVariable String username) {
        User user = userService.getUserByUsername(username);
        if (user != null && user.getFactoryName() != null) {
            Factory factory = new Factory();
            factory.setFactoryName(user.getFactoryName());
            factory.setFactoryDescription(user.getFactoryDescription());
            factory.setContactEmail(user.getContactEmail());
            return ResponseEntity.ok(factory);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    @GetMapping("/factoryName/{factoryName}")
    public ResponseEntity<Factory> getFactoryByFactoryName(@PathVariable String factoryName) {
        Factory factory = factoryService.getFactoryByFactoryName(factoryName);
        if (factory != null) {
            return ResponseEntity.ok(factory);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
