package com.example.springboottest.service;

import com.example.springboottest.entity.User;
import com.example.springboottest.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {
    @Autowired
    UserRepository userRepository;

    public User register(User user){
        Optional<User> existingUser= userRepository.findByEmail(user.getEmail());
        if(existingUser.isPresent()){
            throw new RuntimeException("User already exists");
        }
        return userRepository.save(user);
    }
}
