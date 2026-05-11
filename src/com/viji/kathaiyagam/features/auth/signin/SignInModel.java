package com.viji.kathaiyagam.features.auth.signin;

import com.viji.kathaiyagam.data.repository.BookStoreDB;

public class SignInModel {

    private final SignInView signInView;
    private final BookStoreDB db;

    public SignInModel(SignInView signInView) {
        this.signInView = signInView;
        this.db = BookStoreDB.getInstance();
    }

    public void authenticate(String email, String password) {
        if (email == null || email.trim().isEmpty()) {
            signInView.onSignInFailed("Email cannot be empty.");
            return;
        }
        if (password == null || password.isEmpty()) {
            signInView.onSignInFailed("Password cannot be empty.");
            return;
        }
        System.out.println();
        db.authenticate(email, password)
                .ifPresentOrElse(signInView::onSignInSuccessful,
                        () -> signInView.onSignInFailed("Invalid Email or password."));
    }
}
