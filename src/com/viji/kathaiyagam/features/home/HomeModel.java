package com.viji.kathaiyagam.features.home;

import com.viji.kathaiyagam.data.dto.User;

public class HomeModel {

    private final HomeView homeView;

    public HomeModel(HomeView homeView) {
        this.homeView = homeView;
    }

    public void init(User user) {
        if (user == null || user.getRole() == null) {
            homeView.showUnauthorized();
            return;
        }
        switch (user.getRole()) {
            case ADMIN -> homeView.showAdminMenu();
            case CUSTOMER -> homeView.showCustomerMenu();
            default -> homeView.showUnauthorized();
        }
    }
}
