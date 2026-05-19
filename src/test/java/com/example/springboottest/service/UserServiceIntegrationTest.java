package com.example.springboottest.service;

import com.example.springboottest.entity.User;
import com.example.springboottest.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@SpringBootTest
class UserServiceIntegrationTest {
    //real bean
    @Autowired
    private UserService userService;

    @Autowired
    private UserRepository userRepository;

    @BeforeEach
    void setUp(){
        //clean db after every test
        userRepository.deleteAll();
    }
    //1. new user -> should save and return with id
    @Test
    @DisplayName("register - should save user and return with generated id")
    void registerWhenNewUserShouldSaveAndReturnWithId(){
        //Arrange
        User user=new User(0,"ram","ram@gmail.com","1234");

        //Act
        User savedUser = userService.register(user);

        //Assert
        assertThat(savedUser).isNotNull();
        assertThat(savedUser.getId()).isGreaterThan(0);
        assertThat(savedUser.getName()).isEqualTo(user.getName());
        assertThat(savedUser.getEmail()).isEqualTo(user.getEmail());
    }

    //2. duplicate email should throw RuntimeException
    @Test
    @DisplayName("register = should Throw RuntimeException when email already exists")
    void registerWhenEmailAlreadyExistsShouldThrowException(){
        //Arrange
        //save first user directly in db
        userRepository.save(new User(0, "ram", "ram@gmail.com", "1234"));
        //try to register with same email
        User duplicateUser=new User(0, "shyam", "ram@gmail.com", "12345");

        //Act + Assert
        assertThatThrownBy(() -> userService.register(duplicateUser))
                .isInstanceOf(RuntimeException.class)
                .hasMessageContaining("User already exists");
    }
}
