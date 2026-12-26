package com.example.order_admin.stack;

import com.example.order_admin.queue.FoodRequestNode;

public class CompletedOrderStack {

    CompletedOrderNode top;

    public CompletedOrderStack(){
        this.top = null;
    }

    // method to add object into stack
    public void push(CompletedOrderRecord record){
        CompletedOrderNode newNode = new CompletedOrderNode(record);

        if (top == null){
            top = newNode;
            return;
        }
        else {
            newNode.next = top;
            top = newNode;
            return;
        }
    }

    // method to delete object from the stack
    public CompletedOrderRecord pop(){
        if (top == null) {
            return null;
        }
        else {
            CompletedOrderNode temp = top;
            top = top.next;
            return temp.record;
        }
    }

    // method to return the top
    public CompletedOrderRecord peek(){
        if (top == null) {
            return null;
        }
        return top.record;
    }

    // method to print all object in stack list
    public void printStack(){
        CompletedOrderNode temp = top;
        if (top == null){
            return;
        }
        else {
            while (temp != null){
                System.out.printf("Order Id : %d || Customer Name : %s || Completion Time : %d \n"
                        ,temp.record.orderId , temp.record.customerName , temp.record.completionTime);
                temp = temp.next;
            }
            return;
        }
    }

    // method to find stack size
    public int findsize(){
        CompletedOrderNode temp = top;
        int count = 0;
        while (temp != null){
            count++;
            temp = temp.next;
        }
        return count;
    }
    // method to find object with given id and return the find object
    public CompletedOrderNode findObject(int id){
        CompletedOrderNode temp = top;
        if (top == null){
            return null;
        }
        if (top.record.orderId == id) {
            return top ;
        }

        while (temp.next != null){
            if (temp.next.record.orderId == id){
                return temp.next;
            }
            temp = temp.next;
        }
        return null;
    }


    /* method to delete object from stack except rule of stack "last  in first out"*/
    public void removeObject(int id){
        CompletedOrderNode temp = top;
        if (top == null){
            return;
        }
        if (top.record.orderId == id) {
            top = top.next;
            return;
        }

        while (temp.next != null){
            if (temp.next.record.orderId == id){
                temp.next = temp.next.next;
                return;
            }
            temp = temp.next;
        }
    }

    /* these are for the adapters */

    // method to return node at selected position in stack
    public CompletedOrderNode onPositionObject(int position){
        CompletedOrderNode temp = top;
        int count = 0;
        while (temp != null){
            if (count == position){
                return temp;
            }
            count++;
            temp = temp.next;
        }
        return temp;
    }

    // method to find order id at given position for adapter
    public int findPosition(int position){
        CompletedOrderNode temp = top;
        int count = 0;
        while (temp != null){
            if (count == position){
                return temp.record.orderId;
            }
            count++;
            temp = temp.next;
        }
        return -1;
    }

}












