package com.viji.kathaiyagam.features.customer.purchasebooks;

import com.viji.kathaiyagam.data.dto.User;
import com.viji.kathaiyagam.features.util.ConsoleInput;

import java.util.Scanner;

public class PurchaseBooksView {

    private final PurchaseBooksModel purchaseBooksModel;
    private final User user;
    private final Scanner scanner;

    public PurchaseBooksView(User user) {
        this.user = user;
        this.purchaseBooksModel = new PurchaseBooksModel(this);
        this.scanner = ConsoleInput.getConsoleInput();
    }

    public void init() {
        System.out.println();
        System.out.println("Purchase Books");
        int bookId = promptPositiveInt("Enter book id: ");
        int quantity = promptPositiveInt("Enter quantity: ");
        purchaseBooksModel.purchaseBook(user, bookId, quantity);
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

    void showSuccessMessage(String message) {
        System.out.println(message);
    }

    void showErrorMessage(String message) {
        System.out.println(message);
    }
}
