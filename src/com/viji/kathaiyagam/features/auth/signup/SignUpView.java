package com.viji.kathaiyagam.features.auth.signup;

import com.viji.kathaiyagam.data.dto.User;
import com.viji.kathaiyagam.features.util.ConsoleInput;

import java.util.Scanner;

public class SignUpView {
    private final Scanner scanner;
    private final SignUpModel signUpModel;

    public SignUpView() {
        this.scanner = ConsoleInput.getConsoleInput();
        this.signUpModel = new SignUpModel(this);
    }

    public void init() {
        startSignUp();
    }

    public void startSignUp() {
        System.out.println();
        System.out.println("Create Your Kathiyagam Account");
        boolean firstUser = signUpModel.isFirstUser();
        String userName = promptName();
        String email = promptEmail();
        String password = promptPassword();
        String address = promptAddress();
        String phoneNum = promptPhoneNum();
        if (firstUser)
        {
            System.out.println("First registered user will be created as ADMIN.");
        }
        User user = signUpModel.registerUser(userName, email, password, address, phoneNum);
        System.out.println("Kadhiyagam Account created successfully as " + user.getRole() + ".");
    }

    public String promptName() {
        while (true) {
            System.out.print("Enter Your Name: ");
            String input = scanner.nextLine();
            String error = signUpModel.validateName(input);
            if (error == null) {
                return input.trim();
            }
            showErrorMessage(error);
        }
    }

    public String promptEmail() {
        while (true) {
            System.out.print("Enter your email: ");
            String input = scanner.nextLine();
            String error = signUpModel.validateEmail(input);
            if (error == null) {
                return input.trim();
            }
            showErrorMessage(error);
        }
    }

    private String promptPassword() {
        while (true) {
            System.out.print("Enter password (minimum 8 characters with letters and numbers): ");
            String input = scanner.nextLine();
            String error = signUpModel.validatePassword(input);
            if (error != null) {
                showErrorMessage(error);
                continue;
            }
            System.out.print("Confirm password: ");
            String confirm = scanner.nextLine();
            String confirmError = signUpModel.validateConfirmPassword(input, confirm);
            if (confirmError != null) {
                showErrorMessage(confirmError);
                continue;
            }
            return input;
        }
    }

    private String promptAddress() {
        while (true) {
            System.out.print("Enter your address: ");
            String input = scanner.nextLine();

            String error = signUpModel.validateAddress(input);
            if (error == null) return input.trim();

            showErrorMessage(error);
        }
    }

    private String promptPhoneNum() {
        while (true) {
            System.out.print("Enter your 10 digit mobile number: ");
            String input = scanner.nextLine();
            String error = signUpModel.validateMobile(input);
            if (error == null) return input.trim();
            showErrorMessage(error);
        }
    }

    private void showErrorMessage(String error) {
        System.out.println("Error: " + error);
    }
}
