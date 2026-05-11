package com.viji.kathaiyagam.features.customer.myorders;

import com.viji.kathaiyagam.data.dto.Order;
import com.viji.kathaiyagam.data.dto.User;

import java.util.List;

public class MyOrdersView {

    private final MyOrdersModel myOrdersModel;
    private final User user;

    public MyOrdersView(User user) {
        this.user = user;
        this.myOrdersModel = new MyOrdersModel(this);
    }

    public void init() {
        System.out.println();
        System.out.println("My Orders");
        myOrdersModel.fetchMyOrders(user);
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

    void showErrorMessage(String message) {
        System.out.println(message);
    }
}
