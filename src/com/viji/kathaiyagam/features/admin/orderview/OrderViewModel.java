package com.viji.kathaiyagam.features.admin.orderview;

import com.viji.kathaiyagam.data.dto.Order;
import com.viji.kathaiyagam.data.repository.BookStoreDB;

public class OrderViewModel {

    private final OrderViewView orderViewView;
    private final BookStoreDB db;

    public OrderViewModel(OrderViewView orderViewView) {
        this.orderViewView = orderViewView;
        this.db = BookStoreDB.getInstance();
    }

    public void fetchAllOrders() {
        orderViewView.showOrders(db.getAllOrders());
    }

    public void updateOrderStatus(int orderId, String statusInput) {
        Order.OrderStatus status;
        try {
            status = Order.OrderStatus.valueOf(statusInput.trim().toUpperCase());
        } catch (Exception e) {
            orderViewView.showErrorMessage("Invalid status. Use PENDING/CONFIRMED/SHIPPED/CANCELLED.");
            return;
        }

        try {
            db.updateOrderStatus(orderId, status);
            orderViewView.showSuccessMessage("Order status updated successfully.");
        } catch (IllegalArgumentException e) {
            orderViewView.showErrorMessage(e.getMessage());
        }
    }
}
