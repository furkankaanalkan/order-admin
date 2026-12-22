package com.example.order_admin.stack;

public class CompletedOrderNode {
    public CompletedOrderRecord record;
    public CompletedOrderNode next;

    public CompletedOrderNode (CompletedOrderRecord record){

        this. record = record;
        next = null;
    }
}
