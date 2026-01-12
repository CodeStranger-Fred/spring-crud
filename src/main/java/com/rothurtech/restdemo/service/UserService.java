package com.rothurtech.restdemo.service;

import com.rothurtech.restdemo.asyncservice.AsyncService;
import com.rothurtech.restdemo.entity.User;
import com.rothurtech.restdemo.repository.UserRepository;
import lombok.extern.slf4j.Slf4j;
import org.hibernate.annotations.Cache;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

@Service
public class UserService {
    private final UserRepository repo;
    private final AsyncService asyncService;
    private static final Logger log =
            LoggerFactory.getLogger(UserService.class);

    @Autowired
    public UserService(UserRepository repo, AsyncService asyncService) {
        this.repo = repo;
        this.asyncService = asyncService;
    }

    @Transactional
    @CachePut(value = "users", key = "#result.id")
    public User create(User user) {
        User saved = repo.save(user);
        asyncService.auditLog(saved.getId());

        return saved;
    }

    @Cacheable(value = "users", key = "'all'")
    public List<User> getAll() {
        log.info("Fetching user from DB,get all");
        return repo.findAll();
    }


    public User getById(Long id) {
        return repo.findById(id).orElse(null);
    }

    @Transactional
    @CachePut(value = "users", key = "#id")
    public User update(Long id, User user) {
        User exist = repo.getById(id);
        exist.setName(user.getName());
        exist.setAge(user.getAge());
        exist.setSalary(user.getSalary());

        if (user.getAge() < 0) {
            throw new RuntimeException("Age cannot be negative");
        }

        return repo.save(exist);
    }

    @Caching(evict = {
            @CacheEvict(value = "users", key = "#id"),
            @CacheEvict(value = "users", key = "'all'")
    })
    public void delete(Long id) {
        if (!repo.existsById(id)) {
            throw new RuntimeException("User not found with id" + id);
        }

        repo.deleteById(id);
    }




}
