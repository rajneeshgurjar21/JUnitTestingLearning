package com.example.springboottest.service;

import com.example.springboottest.entity.User;
import com.example.springboottest.repository.UserRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class UserServiceTest {
    @Mock
    UserRepository userRepository;

    @InjectMocks
    UserService userService;

    @Test
    void TestUserRegisterSuccessfully(){
        User requestUser = new User(1, "ram", "ram@email.com", "123");
        when(userRepository.findByEmail(requestUser.getEmail()))
                .thenReturn(Optional.empty()); // no existing user
        when(userRepository.save(requestUser)).thenReturn(requestUser);

        User addedUser = userService.register(requestUser);
        assertEquals(requestUser, addedUser);
    }

    // user already exist failure test case
    @Test
    void TestUserAlreadyExist(){
        User registerUser = new User(1, "ram", "ram@email.com", "123");
        when(userRepository.findByEmail(registerUser.getEmail()))
                .thenReturn(Optional.of(registerUser)); // simulate user already exists

        assertThrows(RuntimeException.class, () -> userService.register(registerUser));
    }


}


