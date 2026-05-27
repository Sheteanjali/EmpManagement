package com.Interface;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.SpringWeb.*;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByUsername(String username);
}