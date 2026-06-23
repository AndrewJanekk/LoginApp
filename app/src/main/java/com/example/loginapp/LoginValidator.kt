package com.example.loginapp

/**
 * Pure validation logic for the login form, kept free of Android dependencies
 * so it can be exercised by fast JVM unit tests.
 */
object LoginValidator {

    private val EMAIL_REGEX = Regex("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")

    fun isValidEmail(email: String): Boolean =
        email.isNotBlank() && EMAIL_REGEX.matches(email)

    fun isValidPassword(password: String): Boolean =
        password.length >= 6

    fun canSubmit(email: String, password: String): Boolean =
        isValidEmail(email) && isValidPassword(password)
}
