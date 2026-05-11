package com.viji.kathaiyagam.features.auth.signin;

import com.viji.kathaiyagam.data.dto.User;
import com.viji.kathaiyagam.features.auth.signup.SignUpView;
import com.viji.kathaiyagam.features.home.HomeView;
import com.viji.kathaiyagam.features.util.ConsoleInput;

import java.util.Scanner;

public class SignInView {

    private final SignInModel signInModel;
    private final Scanner scanner;
    private boolean authenticated;

    public SignInView() {
        this.signInModel = new SignInModel(this);
        this.scanner = ConsoleInput.getConsoleInput();
        this.authenticated = false;
    }

    public void init() {
        System.out.println();
        System.out.println("Sign in to Kadhaiyagam");

        while (!authenticated) {
            promptAndAuthenticate();
            if (authenticated) {
                return;
            }
            if (!promptPostFailureAction()) {
                return;
            }
        }
    }

    private void promptAndAuthenticate() {
        System.out.println();
        System.out.print("Enter your email: ");
        String email = scanner.nextLine();
        System.out.print("Enter your password: ");
        String password = scanner.nextLine();
        signInModel.authenticate(email == null ? null : email.trim(), password);
    }

    private boolean promptPostFailureAction() {
        while (true) {
            System.out.println();
            System.out.println("1. Retry");
            System.out.println("2. Sign Up");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    return true;
                case "2":
                    new SignUpView().init();
                    return false;
                case "3":
                    System.out.println("Thank you for using Kadhaiyagam");
                    System.exit(0);
                    return false;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }

    void onSignInSuccessful(User user) {
        authenticated = true;
        System.out.println("Welcome, " + user.getUserName() + " (" + user.getRole() + ")");
        new HomeView(user).init();
    }

    void onSignInFailed(String message) {
        System.out.println(message);
    }

    void showErrorMessage(String message) {
        System.out.println(message);
    }
}
