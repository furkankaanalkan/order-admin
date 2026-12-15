package com.example.order_admin.queue;

public class FoodRequestNode {

    FoodRequest request;
    FoodRequestNode next;

    public FoodRequestNode (FoodRequest request){
        this.request = request;
        this.next = null;
    }
}
