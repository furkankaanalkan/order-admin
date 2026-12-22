package com.example.order_admin.queue;

public class FoodRequestNode {

    public FoodRequest request;
    public FoodRequestNode next;

    public FoodRequestNode (FoodRequest request){
        this.request = request;
        this.next = null;
    }
}
