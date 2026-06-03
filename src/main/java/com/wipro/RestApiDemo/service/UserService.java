package com.wipro.RestApiDemo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.wipro.RestApiDemo.entity.User;
import com.wipro.RestApiDemo.repository.UserRepository;

@Service
public class UserService {

    @Autowired
    UserRepository repo;

    public List<User> getAll() {
        return repo.findAll();
    }

    public Optional<User> getUser(Long id) {
        return repo.findById(id);
    }

    public User addUser(User obj) {
        return repo.save(obj);
    }

    public void deleteUser(Long id) {
        repo.deleteById(id);
    }
}