package com.example.springboottest.repository;

import com.example.springboottest.entity.User;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest  //load only jpa layer + H2
class UserRepositoryTest {

    @Autowired
    private UserRepository userRepository;

    //Healper ready to create user
    private User buildUser(String name,String email){
        User user = new User();
        user.setName(name);
        user.setEmail(email);
        user.setPassword("1234");
        return user;
    }

    //1. findByEmail
    @Test
    @DisplayName("findByEmail - should return user when email exists")
    void findByEmailWhenEmailExistsShouldReturnUser(){
        //Arrange
        User savedUser = userRepository.save(buildUser("ram", "ram@email.com"));

        //Act
        Optional<User> result = userRepository.findByEmail("ram@email.com");

        //Assert
        assertThat(result).isPresent();
        assertThat(result.get().getName()).isEqualTo(savedUser.getName());
        assertThat(result.get().getEmail()).isEqualTo(savedUser.getEmail());
    }

    @Test
    @DisplayName("findByEmail - should return empty Optional when email not found")
    void findByEmailWhenEmailNotExistsShouldReturnEmptyOptional(){
        //Act
        Optional<User> result = userRepository.findByEmail("ram@email.com");

        //Assert
        assertThat(result).isEmpty();
    }

}
