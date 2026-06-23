package com.example.loginapp

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class LoginValidatorTest {

    @Test
    fun validEmail_isAccepted() {
        assertTrue(LoginValidator.isValidEmail("user@example.com"))
    }

    @Test
    fun blankEmail_isRejected() {
        assertFalse(LoginValidator.isValidEmail(""))
    }

    @Test
    fun malformedEmail_isRejected() {
        assertFalse(LoginValidator.isValidEmail("not-an-email"))
        assertFalse(LoginValidator.isValidEmail("user@"))
        assertFalse(LoginValidator.isValidEmail("user@domain"))
    }

    @Test
    fun shortPassword_isRejected() {
        assertFalse(LoginValidator.isValidPassword("12345"))
    }

    @Test
    fun longEnoughPassword_isAccepted() {
        assertTrue(LoginValidator.isValidPassword("123456"))
    }

    @Test
    fun canSubmit_requiresBothValid() {
        assertTrue(LoginValidator.canSubmit("user@example.com", "secret1"))
        assertFalse(LoginValidator.canSubmit("user@example.com", "123"))
        assertFalse(LoginValidator.canSubmit("bad", "secret1"))
    }
}
