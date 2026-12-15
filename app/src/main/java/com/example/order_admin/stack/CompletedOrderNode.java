package com.example.order_admin.stack;

public class CompletedOrderNode {
    CompletedOrderRecord record;
    CompletedOrderNode next;

    public CompletedOrderNode (CompletedOrderRecord record){

        this. record = record;
        next = null;
    }
}
