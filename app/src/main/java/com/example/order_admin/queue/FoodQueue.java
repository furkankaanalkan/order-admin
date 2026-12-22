package com.example.order_admin.queue;

import com.example.order_admin.linkedList.Order;
import com.example.order_admin.linkedList.OrderNode;

public class FoodQueue {

    FoodRequestNode head;

    FoodRequestNode tail;

    public FoodQueue() {
        head = null;
        tail = null;
    }

    public void enqueue(FoodRequest request) {
        FoodRequestNode newNode = new FoodRequestNode(request);

        if (head == null) {
            head = tail = newNode;
            return;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
    }

    public FoodRequest dequeue() {
        FoodRequestNode temp = head;
        if (head == null) {
            return null;
        }
        if (head.next == null) {
            head = tail = null;
            return temp.request;
        } else {
            head = head.next;
            return temp.request;
        }
    }

    public int size() {
        FoodRequestNode temp = head;
        int count = 0;

        while (temp != null) {
            count++;
            temp = temp.next;
        }

        return count;
    }

    public void printQueue() {
        FoodRequestNode temp = head;

        while (temp != null) {
            System.out.printf("Order Id : %d || Food Request Count : %d || Request Time %d \n"
                    , temp.request.orderId, temp.request.foodRequestCount, temp.request.requestTime);
            temp = temp.next;
        }
    }

    public int findPosition(int position) {
        FoodRequestNode temp = head;
        int count = 0;
        while (temp != null) {
            if (count == position) {
                return temp.request.orderId;
            }
            count++;
            temp = temp.next;
        }
        return -1;
    }

    public FoodRequestNode onPositionObject(int position) {
        FoodRequestNode temp = head;
        int count = 0;
        while (temp != null) {
            if (count == position) {
                return temp;
            }
            count++;
            temp = temp.next;
        }
        return temp;
    }

    public void removeObject(int id) {
        FoodRequestNode temp = head;

        if (head == null) {
            return;
        }
        if (head.request.orderId == id){
            head = head.next;
            if (head == null){
                tail = null;
            }
        }

        while (temp.next != null) {
            if (temp.next == tail) {
                temp.next = null;
                tail = temp;
                return;
            }
            if (id == temp.next.request.orderId) {
                temp.next = temp.next.next;
                return;
            }
            temp = temp.next;
        }
    }

    public boolean findFootRequest(int id) {
        FoodRequestNode temp = head;
        if (temp == null) {
            return false;
        }
        while (temp != null) {
            if (temp.request.orderId == id) {
                return true;
            }
            temp = temp.next;
        }
        return false;
    }

}















