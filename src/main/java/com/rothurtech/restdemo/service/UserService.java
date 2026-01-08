package com.rothurtech.restdemo.service;

import com.rothurtech.restdemo.entity.User;
import com.rothurtech.restdemo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    private final UserRepository repo;

    @Autowired
    public UserService(UserRepository repo) {
        this.repo = repo;
    }

    public User create(User user) {
        return repo.save(user);
    }

    public List<User> getAll() {
        return repo.findAll();
    }

    public User getById(Long id) {
        return repo.findById(id).orElseThrow(() -> new RuntimeException("User not found with id" + id));
    }

    public User update(Long id, User user) {
        User exist = repo.getById(id);
        exist.setName(user.getName());
        exist.setAge(user.getAge());
        exist.setSalary(user.getSalary());
        return repo.save(exist);
    }

    public void delete(Long id) {
        if (!repo.existsById(id)) {
            throw new RuntimeException("User not found with id" + id);
        }

        repo.deleteById(id);
    }




}
