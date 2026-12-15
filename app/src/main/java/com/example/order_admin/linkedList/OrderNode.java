package com.example.order_admin.linkedList;

public class OrderNode {
    Order order;
    OrderNode next;

    public OrderNode(Order order){
        this.order = order;
        next = null;
    }
}
