package org.example;

public class UserValidator {

    public boolean isValidEmail(String email) {
        if (email == null) return false;
        return email.contains("@") && email.contains(".");
    }

    public boolean isValidPassword(String password) {
        if (password == null) return false;
        return password.length() >= 8;
    }
}
