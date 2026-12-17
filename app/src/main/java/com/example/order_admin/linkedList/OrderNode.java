package com.example.order_admin.linkedList;

public class OrderNode {
    public Order order;
    public OrderNode next;

    public OrderNode(Order order){
        this.order = order;
        next = null;
    }
}
