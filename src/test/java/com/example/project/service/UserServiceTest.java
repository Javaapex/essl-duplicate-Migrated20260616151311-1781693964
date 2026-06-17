package com.example.project.service;

import com.example.project.model.User;
import com.example.project.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserService userService;

    @BeforeEach
    void setup() {
        when(userRepository.findAll()).thenReturn(List.of(new User()));
        when(userRepository.findUserByEmail(any())).thenReturn(Optional.of(new User()));
        when(userRepository.save(any())).thenReturn(new User());
    }

    @Test
    void testGetUsers() {
        List<User> users = userService.getUsers();
        assertThat(users).isNotNull();
        assertThat(users).isNotEmpty();
    }

    @Test
    void testGetUserByEmail() {
        User user = userService.getUserByEmail("test@example.com");
        assertThat(user).isNotNull();
    }

    @Test
    void testGetUserByEmail_ThrowsException() {
        assertThatThrownBy(() -> userService.getUserByEmail("non-existent@example.com"))
                .isInstanceOf(IllegalStateException.class)
                .hasMessageContaining("user with email: non-existent@example.com doesn't exist");
    }

    @Test
    void testGetUser_ThrowsException() {
        assertThatThrownBy(() -> userService.getUser("test@example.com", "wrong-password"))
                .isInstanceOf(IllegalStateException.class)
                .hasMessageContaining("password is not correct for email: test@example.com");
    }

    @Test
    void testAddNewUser() {
        User user = new User();
        userService.addNewUser(user);
        when(userRepository.findUserByEmail(user.getEmail())).thenReturn(Optional.empty());
        userService.addNewUser(user);
        assertThatThrownBy(() -> userService.addNewUser(user))
                .isInstanceOf(IllegalStateException.class)
                .hasMessageContaining("email already taken");
    }

    @Test
    void testUpdateUser() {
        User user = new User();
        userService.updateUser("test@example.com", user);
        when(userRepository.findUserByEmail("test@example.com")).thenReturn(Optional.of(user));
        userService.updateUser("test@example.com", user);
        User updatedUser = new User();
        updatedUser.setFirstname("John");
        userService.updateUser("test@example.com", updatedUser);
        User existing = userService.getUserByEmail("test@example.com");
        assertThat(existing.getFirstname()).isEqualTo("John");
    }

    @Test
    void testDeleteUserByEmail() {
        User user = new User();
        userService.deleteUserByEmail("test@example.com");
        when(userRepository.findUserByEmail("test@example.com")).thenReturn(Optional.empty());
        userService.deleteUserByEmail("test@example.com");
        assertThatThrownBy(() -> userService.deleteUserByEmail("test@example.com"))
                .isInstanceOf(IllegalStateException.class)
                .hasMessageContaining("user with email: test@example.com doesn't exist");
    }
}