package com.kishore.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.kishore.ntity.User;

public interface UserRepo extends JpaRepository<User, Integer> {
    User findByEmailAndPassword(String email, String password);
    User findByEmail(String email);
}
