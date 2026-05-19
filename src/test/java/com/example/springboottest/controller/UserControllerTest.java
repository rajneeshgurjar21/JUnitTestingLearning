package com.example.springboottest.controller;

import com.example.springboottest.entity.User;
import com.example.springboottest.exception.GlobalExceptionHandler;
import com.example.springboottest.service.UserService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.http.MediaType;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;


@ExtendWith(MockitoExtension.class)
public class UserControllerTest {
    @Mock
    private UserService userService;

    @InjectMocks
    private UserController userController;

    // simulates HTTP calls without real server
    private MockMvc mockMvc;

    //converts User Object <-> JSON
    private ObjectMapper objectMapper;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(userController)
                .setControllerAdvice(new GlobalExceptionHandler())
                .build();
        objectMapper = new ObjectMapper();
    }

    //1. Valid User -> 200 Ok+ correct response body
    @Test
    @DisplayName("POST /regiser = shold return 200 OK when user is valid and saved")
    void registerWhenValidUserShouldReturn200andSavedUser() throws Exception{
        //Arrange
        User inputUser = new User(0, "ram", "ram@email.com","1234");
        User savedUser = new User(1, "ram", "ram@email.com", "1234");

        when(userService.register(any(User.class))).thenReturn(savedUser);

        //Act + Assert
        mockMvc.perform(post("/api/user/register")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(inputUser)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("ram"))
                .andExpect(jsonPath("$.email").value("ram@email.com"))
                .andExpect(jsonPath("$.password").value("1234"));

        verify(userService , times(1)).register(any(User.class));
    }

    //2.duplicate email -> server throws -> 500 response
    @Test
    @DisplayName("POST /register - should retirn 500 when email already exists")
    void registerWhenEmailAlreadyExistsShouldReturn500() throws Exception{
        //Arrange
        when(userService.register(any(User.class))).thenThrow(new RuntimeException("Email already exists"));

        User inputUser = new User(0, "ram", "ram@email.com", "1234");

        //Act + Assert
        mockMvc.perform(post("/api/user/register")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(inputUser)))
                .andExpect(status().isInternalServerError())
                .andExpect(jsonPath("$.message").value("Email already exists"))
        .andExpect(jsonPath("$.code").value("RUNTIME_ERROR"));
        verify(userService, times(1)).register(any(User.class));
    }

}
