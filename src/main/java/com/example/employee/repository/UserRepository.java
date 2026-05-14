package com.example.employee.repository;

import com.example.employee.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UserRepository extends JpaRepository<User, Long> {

    boolean existsByName(String name);

    List<User> findByNameContaining(String keyword);
}