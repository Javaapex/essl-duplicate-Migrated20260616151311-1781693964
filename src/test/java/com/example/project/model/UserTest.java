package com.example.project.model;

import com.example.project.model.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.time.Period;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class UserTest {

    @Mock
    private LocalDate dob;

    @InjectMocks
    private User user;

    @BeforeEach
    void setup() {
        user = new User();
    }

    @Test
    void testGetAge_NullDob_ReturnsNull() {
        user.setDob(null);
        assertThat(user.getAge()).isNull();
    }

    @Test
    void testGetAge_RecentDob_ReturnsCorrectAge() {
        when(dob.isAfter(LocalDate.now().minusYears(1))).thenReturn(true);
        user.setDob(dob);
        assertThat(user.getAge()).isEqualTo(1);
    }

    @Test
    void testGetAge_OldDob_ReturnsCorrectAge() {
        when(dob.isAfter(LocalDate.now().minusYears(100))).thenReturn(true);
        user.setDob(dob);
        assertThat(user.getAge()).isEqualTo(100);
    }

    @Test
    void testGetAge_NullDob_ThrowsNullPointerException() {
        assertThrows(NullPointerException.class, user::getAge);
    }

    @Test
    void testGetAge_EmptyDob_ThrowsNullPointerException() {
        user.setDob(LocalDate.MIN);
        assertThrows(NullPointerException.class, user::getAge);
    }
}