package com.example.order_admin.queue;

public class FoodRequest {
    public int orderId;
    public int foodRequestCount;
    public long requestTime;

    public FoodRequest (int orderId, int foodRequestCount, long requestTime){
        this.orderId = orderId;
        this.foodRequestCount = foodRequestCount;
        this.requestTime = requestTime;
    }
}
