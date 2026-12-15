package com.example.order_admin.linkedList;

public class Order {
    int orderId;
    String customerName;
    int tableNumber;
    int itemCount;
    long orderTime;
    public Order (int orderId, String customerName, int tableNumber, int itemCount, long orderTime){

        this.orderId = orderId;
        this.customerName = customerName;
        this.tableNumber = tableNumber;
        this.itemCount = itemCount;
        this.orderTime = orderTime;
    }
}
