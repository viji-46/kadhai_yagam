package com.viji.kathaiyagam.features.auth.signup;

import com.viji.kathaiyagam.data.dto.User;
import com.viji.kathaiyagam.data.repository.BookStoreDB;

public class SignUpModel {

    private final BookStoreDB db;

    public SignUpModel(SignUpView signUpView) {
        this.db = BookStoreDB.getInstance();
    }

    public boolean isFirstUser() {
        return db.isFirstUser();
    }

    public String validateName(String input) {
        if (input == null || input.trim().isEmpty()) {
            return "Name cannot be empty.";
        }
        if (input.trim().length() < 3) {
            return "Name must be at least 3 characters.";
        }
        return null;
    }

    public String validateEmail(String input) {
        if (input == null || input.trim().isEmpty()) {
            return "Email cannot be empty.";
        }
        String trimmed = input.trim();
        if (!trimmed.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            return "Please enter a valid email.";
        }
        if (db.emailExists(trimmed)) {
            return "Email already registered.";
        }
        return null;
    }

    public String validatePassword(String input) {
        if (input == null || input.length() < 8) {
            return "Password must be at least 8 characters.";
        }
        if (!input.matches(".*[A-Za-z].*") || !input.matches(".*\\d.*")) {
            return "Password must contain letters and numbers.";
        }
        return null;
    }

    public String validateConfirmPassword(String password, String confirmPassword) {
        if (confirmPassword == null || !confirmPassword.equals(password)) {
            return "Password and confirm password do not match.";
        }
        return null;
    }

    public String validateAddress(String input) {
        if (input == null || input.trim().isEmpty()) {
            return "Address cannot be empty.";
        }
        if (input.trim().length() < 10) {
            return "Address should be at least 10 characters.";
        }
        return null;
    }

    public String validateMobile(String input) {
        if (input == null || !input.trim().matches("\\d{10}")) {
            return "Mobile number must be exactly 10 digits.";
        }
        return null;
    }

    public User registerUser(String userName, String email, String password, String address, String phoneNum) {
        return db.addUser(userName, email, password, address, phoneNum);
    }
}
