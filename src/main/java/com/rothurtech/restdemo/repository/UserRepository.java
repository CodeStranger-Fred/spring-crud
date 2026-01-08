package com.rothurtech.restdemo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.rothurtech.restdemo.entity.User;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User,Long> {
}
