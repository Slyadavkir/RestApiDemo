package com.wipro.RestApiDemo.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.wipro.RestApiDemo.entity.User;
import com.wipro.RestApiDemo.service.UserService;

@RestController
@RequestMapping("/user")
public class LoginController {

    @Autowired
    UserService service;

    @GetMapping("/{id}")
    public String getUser(@PathVariable Long id) {

        Optional<User> userop = service.getUser(id);

        if (userop.isPresent()) {
            return "User found : " + userop.get();
        } else {
            return "User not found!";
        }
    }

    @GetMapping
    public List<User> getUsers() {
        return service.getAll();
    }

    @PostMapping("/add")
    public User addUser(@RequestBody User obj) {
        return service.addUser(obj);
    }

    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable Long id) {

        service.deleteUser(id);

        return "User with id : " + id + " is deleted!";
    }

    @PutMapping("/{id}")
    public String updateUser(@PathVariable Long id,
                             @RequestBody User obj) {

        return "User with id : " + id + " is updated : " + obj;
    }

    @PatchMapping("/{id}")
    public String updateUserPartially(@PathVariable Long id,
                                      @RequestParam String name) {

        return "User with id : " + id + " is updated : " + name;
    }
}