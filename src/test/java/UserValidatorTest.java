package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class UserValidatorTest {

    private final UserValidator validator = new UserValidator();

    @Test
    void validEmail_returnsTrue() {
        assertTrue(validator.isValidEmail("user@example.com"));
    }

    @Test
    void invalidEmail_returnsFalse() {
        assertFalse(validator.isValidEmail("userexample.com"));
    }

    @Test
    void validPassword_returnsTrue() {
        assertTrue(validator.isValidPassword("password123"));
    }

    @Test
    void shortPassword_returnsFalse() {
        assertFalse(validator.isValidPassword("12345"));
    }

    @Test
    void nullPassword_returnsFalse() {
        assertFalse(validator.isValidPassword(null));
    }
}
