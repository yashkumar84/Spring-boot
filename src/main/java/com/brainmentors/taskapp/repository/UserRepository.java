package com.brainmentors.taskapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.brainmentors.taskapp.models.User;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
}
