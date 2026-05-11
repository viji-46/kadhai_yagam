package com.viji.kathaiyagam.features.customer.myorders;

import com.viji.kathaiyagam.data.dto.Order;
import com.viji.kathaiyagam.data.dto.User;
import com.viji.kathaiyagam.data.repository.BookStoreDB;

import java.util.List;

public class MyOrdersModel {

    private final MyOrdersView myOrdersView;
    private final BookStoreDB db;

    public MyOrdersModel(MyOrdersView myOrdersView) {
        this.myOrdersView = myOrdersView;
        this.db = BookStoreDB.getInstance();
    }

    public void fetchMyOrders(User user) {
        if (user == null) {
            myOrdersView.showErrorMessage("User session is invalid. Please sign in again.");
            return;
        }
        List<Order> orders = db.getOrdersByUserId(user.getUserId());
        myOrdersView.showOrders(orders);
    }
}
