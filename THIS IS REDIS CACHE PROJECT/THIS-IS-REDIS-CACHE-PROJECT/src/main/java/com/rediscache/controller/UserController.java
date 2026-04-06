package com.rediscache.controller;

import com.rediscache.entity.User;
import com.rediscache.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;

@RestController

public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }


    // http://localhost:6061/add
    @PostMapping("/add")
    public String addUsers(@RequestBody User user) {
        return userService.addUser(user);


    }


    // http://localhost:6061/user=1
    @GetMapping("/user/{id}")
    public User getUser(@PathVariable Long id) {
        User user = userService.getUser(id);
        return user;

    }


    // http://localhost:6061/users
    @GetMapping("/users")
    public Collection<User> getAllUsers() {
       return userService.getAllUser();

    }

}
