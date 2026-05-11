package com.viji.kathaiyagam.features.admin.orderview;

import com.viji.kathaiyagam.data.dto.Order;
import com.viji.kathaiyagam.features.util.ConsoleInput;

import java.util.List;
import java.util.Scanner;

public class OrderViewView {

    private final OrderViewModel orderViewModel;
    private final Scanner scanner;

    public OrderViewView() {
        this.orderViewModel = new OrderViewModel(this);
        this.scanner = ConsoleInput.getConsoleInput();
    }

    public void init() {
        while (true) {
            System.out.println();
            System.out.println("Order Management");
            System.out.println("1. View all orders");
            System.out.println("2. Update order status");
            System.out.println("3. Back");
            System.out.print("Choose an option: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    orderViewModel.fetchAllOrders();
                    break;
                case "2":
                    updateStatusFlow();
                    break;
                case "3":
                    return;
                default:
                    showErrorMessage("Invalid option. Please try again.");
            }
        }
    }

    private void updateStatusFlow() {
        int orderId = promptPositiveInt("Enter order id: ");
        System.out.print("Enter status (PENDING/CONFIRMED/SHIPPED/CANCELLED): ");
        String status = scanner.nextLine();
        orderViewModel.updateOrderStatus(orderId, status);
    }

    private int promptPositiveInt(String label) {
        while (true) {
            System.out.print(label);
            String input = scanner.nextLine();
            try {
                int value = Integer.parseInt(input.trim());
                if (value <= 0) {
                    showErrorMessage("Value should be greater than zero.");
                    continue;
                }
                return value;
            } catch (NumberFormatException e) {
                showErrorMessage("Please enter a valid number.");
            }
        }
    }

    void showOrders(List<Order> orders) {
        if (orders == null || orders.isEmpty()) {
            System.out.println("No orders found.");
            return;
        }
        for (Order order : orders) {
            System.out.println(order);
        }
    }

    void showSuccessMessage(String message) {
        System.out.println(message);
    }

    void showErrorMessage(String message) {
        System.out.println(message);
    }
}
