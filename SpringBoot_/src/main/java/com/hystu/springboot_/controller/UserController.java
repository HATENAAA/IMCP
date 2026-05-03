package com.hystu.springboot_.controller;

import com.hystu.springboot_.entity.Factory;
import com.hystu.springboot_.entity.User;
import com.hystu.springboot_.service.AuthService;
import com.hystu.springboot_.service.FactoryService;
import com.hystu.springboot_.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/users")
public class UserController {

    private final AuthService authService;
    private final FactoryService factoryService;

    @Autowired
    public UserController(AuthService authService, FactoryService factoryService) {
        this.authService = authService;
        this.factoryService = factoryService;
    }

    @Autowired
    private UserService userService;

    @PostMapping("/registerUser")
    public ResponseEntity<String> registerUser(@RequestBody User user) {
        try {
            // Check if username already exists
            if (userService.existsByUsername(user.getUsername())) {
                return ResponseEntity.badRequest().body("Username already exists");
            }

            // Validate and process registration based on role
            switch (user.getRole()) {
                case "superAdmin":
                    // Validate contactEmail and realName for superAdmin
                    if (user.getContactEmail() == null || user.getRealName() == null) {
                        return ResponseEntity.badRequest().body("Contact email and real name are required for superAdmin registration");
                    }
                    userService.registerSuperAdmin(user);
                    break;
                case "factoryAdmin":
                    // Validate factoryName and factoryDescription
                    if (user.getFactoryName() == null || user.getFactoryDescription() == null) {
                        return ResponseEntity.badRequest().body("Factory name and description are required");
                    }
                    userService.registerFactoryAdmin(user);
                    break;
                case "distributor":
                    userService.registerDistributor(user);
                    break;
                default:
                    return ResponseEntity.badRequest().body("Invalid registration type");
            }

            return ResponseEntity.ok("User registered successfully");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Failed to register user: " + e.getMessage());
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody User loginRequest) {
        try {
            // Perform login operation based on username and password
            User user = userService.login(loginRequest.getUsername(), loginRequest.getPassword());
            if (user != null) {
                return ResponseEntity.ok(user);
            } else {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Incorrect username or password");
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Failed to login: " + e.getMessage());
        }
    }




    @GetMapping("/allUsers")
    public ResponseEntity<List<User>> getAllUsers() {
        List<User> users = userService.getAllUsers();
        return ResponseEntity.ok(users);
    }

    @GetMapping("/allFactories")
    public ResponseEntity<List<Factory>> getAllFactories() {
        List<Factory> factories = factoryService.getAllFactories();
        return ResponseEntity.ok(factories);
    }

    @GetMapping("/username/{username}")
    public ResponseEntity<User> getUserByUsername(@PathVariable String username) {
        User user = userService.getUserByUsername(username);
        if (user != null) {
            return ResponseEntity.ok(user);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
