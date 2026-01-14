package org.example;

public class Main {
    public static void main(String[] args) {
        TextUtils utils = new TextUtils();
        UserValidator validator = new UserValidator();

        System.out.println(utils.length("Hello"));
        System.out.println(validator.isValidEmail("user@example.com"));
    }
}
