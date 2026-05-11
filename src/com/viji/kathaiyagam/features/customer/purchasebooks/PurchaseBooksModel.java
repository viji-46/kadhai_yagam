package com.viji.kathaiyagam.features.customer.purchasebooks;

import com.viji.kathaiyagam.data.dto.Order;
import com.viji.kathaiyagam.data.dto.User;
import com.viji.kathaiyagam.data.repository.BookStoreDB;

public class PurchaseBooksModel {

    private final PurchaseBooksView purchaseBooksView;
    private final BookStoreDB db;

    public PurchaseBooksModel(PurchaseBooksView purchaseBooksView) {
        this.purchaseBooksView = purchaseBooksView;
        this.db = BookStoreDB.getInstance();
    }

    public void purchaseBook(User user, int bookId, int quantity) {
        if (user == null) {
            purchaseBooksView.showErrorMessage("Invalid session. Please sign in again.");
            return;
        }
        try {
            Order order = db.placeOrder(user.getUserId(), bookId, quantity);
            purchaseBooksView.showSuccessMessage("Order placed successfully. Order ID: " + order.getOrderId()
                    + ", Total: " + order.getTotalPrice());
        } catch (IllegalArgumentException | IllegalStateException e) {
            purchaseBooksView.showErrorMessage(e.getMessage());
        }
    }
}
