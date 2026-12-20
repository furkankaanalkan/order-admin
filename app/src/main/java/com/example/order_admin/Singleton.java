package com.example.order_admin;

import com.example.order_admin.linkedList.OrderList;
import com.example.order_admin.linkedList.OrderNode;
import com.example.order_admin.queue.FoodQueue;
import com.example.order_admin.sortingAlgorithm.RestaurantSystem;
import com.example.order_admin.stack.CompletedOrderStack;

public class Singleton {

    private OrderNode selectedOrderNode;
    private RestaurantSystem selectedSystem;

    private OrderList selectedList;
    private FoodQueue selectedQueue;
    private CompletedOrderStack selectedCompletedOrderStack;
    private static Singleton singleton;

    private Singleton() {

    }

    public OrderNode getSelectedOrderNode(){
        return selectedOrderNode;
    }
    public void setSelectedOrderNode(OrderNode selectedOrderNode){
        this.selectedOrderNode = selectedOrderNode;
    }
    public RestaurantSystem getSelectedSystem() {
        return selectedSystem;
    }
    public void setSelectedSystem(RestaurantSystem selectedSystem) {
        this.selectedSystem = selectedSystem;
    }

    public OrderList getSelectedList() {
        return selectedList;
    }

    public void setSelectedList(OrderList selectedList) {
        this.selectedList = selectedList;
    }

    public void setSelectedQueue(FoodQueue selectedQueue) {
        this.selectedQueue = selectedQueue;
    }

    public FoodQueue getSelectedQueue() {
        return selectedQueue;
    }

    public void setSelectedCompletedOrderStack(CompletedOrderStack selectedCompletedOrderStack) {
        this.selectedCompletedOrderStack = selectedCompletedOrderStack;
    }

    public CompletedOrderStack getSelectedCompletedOrderStack() {
        return selectedCompletedOrderStack;
    }

    public static Singleton getInstance() {
        if (singleton == null) {
            singleton = new Singleton();
        }

        return singleton;

    }

}