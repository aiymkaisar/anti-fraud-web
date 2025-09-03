package com.example.practice3.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.practice3.model.User;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByLogin(String login);
    Optional<User> findByEmail(String email); // ← ДОБАВЬ ЭТО
    boolean existsByLogin(String login);
}
