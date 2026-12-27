package com.example.order_admin;

import com.example.order_admin.linkedList.OrderList;
import com.example.order_admin.linkedList.OrderNode;
import com.example.order_admin.queue.FoodQueue;
import com.example.order_admin.queue.FoodRequestNode;
import com.example.order_admin.sortingAlgorithm.RestaurantSystem;
import com.example.order_admin.stack.CompletedOrderNode;
import com.example.order_admin.stack.CompletedOrderStack;

/* The Class to store selected object  */

public class Singleton {

    private OrderNode selectedOrderNode;
    private FoodRequestNode selectedFootRequestNode;
    private CompletedOrderNode selectedCompletedOrderNode;
    private RestaurantSystem selectedSystem;
    private OrderList selectedList;
    private FoodQueue selectedQueue;
    private CompletedOrderStack selectedCompletedOrderStack;
    private static Singleton singleton;

    private CompletedOrderStack deletedList;

    private Singleton() {

    }

    public OrderNode getSelectedOrderNode(){
        return selectedOrderNode;
    }
    public void setSelectedOrderNode(OrderNode selectedOrderNode){
        this.selectedOrderNode = selectedOrderNode;
    }

    public void setSelectedFootRequestNode(FoodRequestNode selectedFootRequestNode) {
        this.selectedFootRequestNode = selectedFootRequestNode;
    }

    public FoodRequestNode getSelectedFootRequestNode() {
        return selectedFootRequestNode;
    }

    public void setSelectedCompletedOrderNode(CompletedOrderNode selectedCompletedOrderNode) {
        this.selectedCompletedOrderNode = selectedCompletedOrderNode;
    }

    public CompletedOrderNode getSelectedCompletedOrderNode() {
        return selectedCompletedOrderNode;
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

    public CompletedOrderStack getDeletedList(){
        return deletedList;
    }

    public void setDeletedList(CompletedOrderStack deletedList) {
        this.deletedList = deletedList;
    }

    public static Singleton getInstance() {
        if (singleton == null) {
            singleton = new Singleton();
        }

        return singleton;

    }

}