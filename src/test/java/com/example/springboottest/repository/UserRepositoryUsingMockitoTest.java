package com.example.springboottest.repository;

import com.example.springboottest.entity.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class UserRepositoryUsingMockitoTest {

    @Mock
    private UserRepository userRepository;

    private User existingUser;

    @BeforeEach
    void setUp(){
        existingUser=new User(1,"ram","ram@email.com","1234");
    }

    //1.email exits shuld return user
    @Test
    @DisplayName("findByEmail = should return user when email exists")
    void findByEmailWhenEmailExistsShouldReturnUser(){
        //Arrange
        when(userRepository.findByEmail("ram@email.com")).thenReturn(Optional.of(existingUser));

        //Act
        Optional<User> result = userRepository.findByEmail("ram@email.com");

        //Assert
        assertThat(result).isPresent();
        assertThat(result.get().getId()).isEqualTo(existingUser.getId());
        assertThat(result.get().getName()).isEqualTo(existingUser.getName());
        assertThat(result.get().getEmail()).isEqualTo(existingUser.getEmail());
        assertThat(result.get().getPassword()).isEqualTo(existingUser.getPassword());

        //verifying findByEmail called exactly one time
        verify(userRepository, times(1)).findByEmail("ram@email.com");
    }

    //2.email not exits shuld return empty
    @Test
    @DisplayName("findByEmail - should return empty Optional when email not found")
    void findByEmailWhenEmailNotExistsShouldReturnEmptyOptional(){
        //Arreange
        when(userRepository.findByEmail("abc@email.com")).thenReturn(Optional.empty());

        //Act
        Optional<User> result = userRepository.findByEmail("abc@email.com");

        //Assert
        assertThat(result).isEmpty();

        //verify
        verify(userRepository, times(1)).findByEmail("abc@email.com");
    }

    //3. null email passed shuld return empty
    @Test
    @DisplayName("shuld return empty when null is passed")
    void findByEmailWhenNullEmailPassedShouldReturnEmpty(){
        //Arrange
        when(userRepository.findByEmail(null)).thenReturn(Optional.empty());

        //Act
        Optional<User> result = userRepository.findByEmail(null);

        //Assert
        assertThat(result).isEmpty();

        //verify
        verify(userRepository, times(1)).findByEmail(null);
    }
}
