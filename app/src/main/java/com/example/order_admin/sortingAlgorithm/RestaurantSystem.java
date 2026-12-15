package com.example.order_admin.sortingAlgorithm;

import com.example.order_admin.linkedList.Order;
import com.example.order_admin.linkedList.OrderList;

import com.example.order_admin.queue.FoodQueue;
import com.example.order_admin.queue.FoodRequest;

import com.example.order_admin.stack.CompletedOrderNode;
import com.example.order_admin.stack.CompletedOrderRecord;
import com.example.order_admin.stack.CompletedOrderStack;

public class RestaurantSystem {
    OrderList orderList;
    FoodQueue foodQueue;
    CompletedOrderStack completedStack;

    public RestaurantSystem(OrderList orderList , FoodQueue foodQueue , CompletedOrderStack completedStack ){
        this.orderList = orderList;
        this.foodQueue = foodQueue;
        this.completedStack = completedStack;
    }

    public void addOrder(Order order){
        orderList.addOrder(order);
        return;
    }

    public void addFoodRequest(FoodRequest request){
        foodQueue.enqueue(request);
        return;
    }

    public void addCompletedOrder(CompletedOrderRecord record){
        completedStack.push(record);
        return;
    }

    public void processFoodRequest(){
        FoodRequest request = foodQueue.dequeue();
        if (request == null){
            System.out.println("No Requests In Process");
            return;
        }
        else{
            Order order = orderList.findOrder(request.orderId);
            if (order == null){
                System.out.println("No order with this Id");
            }
            else{
                CompletedOrderRecord record = new CompletedOrderRecord(request.orderId,order.customerName,System.currentTimeMillis());
                addCompletedOrder(record);
                orderList.removeOrder(request.orderId);
            }
        }
    }

    public void sortOrdersByWaitingTime(){}

    public void printSystemState(){}

}













