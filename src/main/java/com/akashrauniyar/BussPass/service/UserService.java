package com.akashrauniyar.BussPass.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.akashrauniyar.BussPass.model.User;
import com.akashrauniyar.BussPass.repository.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    // Register a new user
    public void registerUser(User user) {
        user.setRole("USER"); // default role
        userRepository.save(user);
    }

    // Validate login credentials
    public User login(String email, String password) {
        User existingUser = userRepository.findByEmail(email);
        if (existingUser != null && existingUser.getPassword().equals(password)) {
            return existingUser;
        }
        return null; // invalid login
    }

    // Get user by email (useful later for dashboard)
    public User getUserByEmail(String email) {
        return userRepository.findByEmail(email);
    }
}
