package com.aftab.backend.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import com.aftab.backend.UserRepository;
import com.aftab.backend.service.UserService;
import com.aftab.backend.User;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api")
public class TestController {

//    private List<User> users = new ArrayList<>();

//    @GetMapping("/greet/{name}")
//    public String greet(@PathVariable String name) {
//        return "Hello " + name + ", welcome to backend!";
//    }
//
//    @PostMapping("/message")
//    public MessageResponse message(@RequestBody MessageRequest request) {
//        return new MessageResponse("You sent: " + request.getText());
//    }

    @Autowired
    private UserService userService;

    @GetMapping("/users")
    public List<User> getUsers() {
        return userService.getAllUsers();
    }

    @PostMapping("/users")
    public User createUser(@RequestBody User user) {
        return userService.createUser(user);
    }

    @DeleteMapping("/users/{id}")
    public String deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return "User deleted successfully";
    }

    @PutMapping("/users/{id}")
    public User updateUser(@PathVariable Long id, @RequestBody User user) {
        return userService.updateUser(id, user);
    }
}