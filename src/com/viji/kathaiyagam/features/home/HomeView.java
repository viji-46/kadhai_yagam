package com.viji.kathaiyagam.features.home;

import com.viji.kathaiyagam.data.dto.User;
import com.viji.kathaiyagam.features.admin.bookmanage.BookManageView;
import com.viji.kathaiyagam.features.admin.orderview.OrderViewView;
import com.viji.kathaiyagam.features.customer.browsebooks.BrowseBooksView;
import com.viji.kathaiyagam.features.customer.myorders.MyOrdersView;
import com.viji.kathaiyagam.features.customer.purchasebooks.PurchaseBooksView;
import com.viji.kathaiyagam.features.util.ConsoleInput;

import java.util.Scanner;

public class HomeView {

    private final HomeModel homeModel;
    private final User user;
    private final Scanner scanner;

    public HomeView(User user) {
        this.homeModel = new HomeModel(this);
        this.user = user;
        this.scanner = ConsoleInput.getConsoleInput();
    }

    public void init() {
        homeModel.init(user);
    }

    void showUnauthorized() {
        System.out.println("Your account role is not set. Contact administrator.");
    }

    void showAdminMenu() {
        while (true) {
            System.out.println();
            System.out.println("Admin Home");
            System.out.println("1. Manage books");
            System.out.println("2. View all orders");
            System.out.println("3. Sign out");
            System.out.print("Choose an option: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    new BookManageView().init();
                    break;
                case "2":
                    new OrderViewView().init();
                    break;
                case "3":
                    System.out.println("You have been signed out.");
                    return;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }

    void showCustomerMenu() {
        while (true) {
            System.out.println();
            System.out.println("Customer Home");
            System.out.println("1. Browse books");
            System.out.println("2. Purchase books");
            System.out.println("3. My orders");
            System.out.println("4. Sign out");
            System.out.print("Choose an option: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    new BrowseBooksView().init();
                    break;
                case "2":
                    new PurchaseBooksView(user).init();
                    break;
                case "3":
                    new MyOrdersView(user).init();
                    break;
                case "4":
                    System.out.println("You have been signed out.");
                    return;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }
}
