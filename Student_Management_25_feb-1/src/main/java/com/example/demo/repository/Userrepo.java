package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

import com.example.demo.entity.User;
import java.util.List;

@Service
public interface Userrepo extends JpaRepository<User, Integer> {
  User findByEmail(String email);
  User findByMobileno(int mobileno);
  boolean existsByEmail(String email);
  boolean existsByMobileno(int mobileno);
}
