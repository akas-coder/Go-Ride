package com.akashrauniyar.BussPass.repository;



import org.springframework.data.jpa.repository.JpaRepository;
import com.akashrauniyar.BussPass.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
    // Find user by email for login
    User findByEmail(String email);
}

