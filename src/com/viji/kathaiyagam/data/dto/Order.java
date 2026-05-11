package com.viji.kathaiyagam.data.dto;

import java.time.LocalDate;
public class Order {

    // fields

    private int orderId;
    private int userId;
    private int bookId;
    private int quantity;
    private double totalPrice;
    private LocalDate orderDateTime;
    private OrderStatus orderStatus;

    // Orderstatus Enum
    public enum OrderStatus
    {
        PENDING, CONFIRMED, SHIPPED, CANCELLED;
    }

    // constructor
    public Order(){};

    // getters

    public int getOrderId()
    {
        return orderId;
    }
    public int getUserId()
    {
        return userId;
    }
    public int getBookId()
    {
        return bookId;
    }
    public int getQuantity()
    {
        return quantity;
    }
    public double getTotalPrice()
    {
        return totalPrice;
    }
    public OrderStatus getOrderStatus()
    {
        return orderStatus;
    }
    public LocalDate getOrderDateTime()
    {
        return orderDateTime;
    }

    // setters
    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public void setBookId(int bookId) {
        this.bookId = bookId;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }

    public void setOrderDateTime(LocalDate orderDateTime) {
        this.orderDateTime = orderDateTime;
    }

    public void setOrderStatus(OrderStatus orderStatus) {
        this.orderStatus = orderStatus;
    }

    @Override
    public String toString() {
        return "Order{" +
                "orderId=" + orderId +
                ", userId=" + userId +
                ", bookId=" + bookId +
                ", quantity=" + quantity +
                ", totalPrice=" + totalPrice +
                ", orderDateTime=" + orderDateTime +
                ", orderStatus=" + orderStatus +
                '}';
    }
}
