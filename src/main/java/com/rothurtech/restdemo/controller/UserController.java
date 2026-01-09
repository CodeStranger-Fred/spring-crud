package com.rothurtech.restdemo.controller;

import com.rothurtech.restdemo.entity.User;
import com.rothurtech.restdemo.exception.APiError;
import com.rothurtech.restdemo.exception.UserNotFoundException;
import com.rothurtech.restdemo.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.Collections;
import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserService service;

    @Autowired
    public UserController(UserService service) {
        this.service = service;
    }

    @GetMapping
    public List<User> getAll(@RequestParam(required = false, defaultValue = "salary")String sort){
        List<User> users = service.getAll();
        if (sort.equals("salary")) {
            Collections.sort(users, (u1, u2) -> Double.compare(u1.getSalary(),u2.getSalary()));
        } else if (sort.equals("age")) {
            Collections.sort(users, (u1, u2) -> Double.compare(u1.getAge(),u2.getAge()));
        }
        return users;
    }

    @GetMapping("/{id}")
    public User getUserById(@PathVariable Long id) {
        User user = service.getById(id);
        if (user == null) {
            throw new UserNotFoundException(id);
        }
        return user;
    }

    //Usually we do the post mapping this way
    @PostMapping
   // @ResponseStatus(value = HttpStatus.CREATED)
    public ResponseEntity<User> create(@Valid @RequestBody User user) {
        User created = service.create(user);
        return new ResponseEntity<>(created,HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public User update(@PathVariable Long id,@RequestBody User user) {
        return service.update(id,user);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<APiError> exceptionHandlerUserNotFound(Exception ex) {
        APiError error = new APiError(Instant.now(), HttpStatus.NOT_FOUND.value(),ex.getMessage());
        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }

}
