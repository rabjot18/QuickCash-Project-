package com.example.template;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import com.example.template.controller.Validation;

import org.junit.Test;

public class ValidationTest {
    @Test
    public void testValidPassword() {
        // Test with a valid password
        String validPassword = "Password@123";
        assertTrue(Validation.isValidPassword(validPassword));
    }

    @Test
    public void testPasswordTooShort() {
        // Test with a password that is too short
        String shortPassword = "Pas@1";
        assertFalse(Validation.isValidPassword(shortPassword));
    }

    @Test
    public void testPasswordNoUppercase() {
        // Test with a password that has no uppercase letter
        String noUppercasePassword = "password@123";
        assertFalse(Validation.isValidPassword(noUppercasePassword));
    }

    @Test
    public void testPasswordNoLowercase() {
        // Test with a password that has no lowercase letter
        String noLowercasePassword = "PASSWORD@123";
        assertFalse(Validation.isValidPassword(noLowercasePassword));
    }

    @Test
    public void testPasswordNoDigit() {
        // Test with a password that has no digit
        String noDigitPassword = "Password@";
        assertFalse(Validation.isValidPassword(noDigitPassword));
    }

    @Test
    public void testPasswordNoSpecialCharacter() {
        // Test with a password that has no special character
        String noSpecialCharPassword = "Password123";
        assertFalse(Validation.isValidPassword(noSpecialCharPassword));
    }

    @Test
    public void testPasswordIsNull() {
        // Test with a null password
        assertFalse(Validation.isValidPassword(null));
    }

    @Test
    public void testPasswordIsEmpty() {
        // Test with an empty password
        assertFalse(Validation.isValidPassword(""));
    }
}
