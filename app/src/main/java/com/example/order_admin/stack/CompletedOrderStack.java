package com.example.order_admin.stack;

public class CompletedOrderStack {

    CompletedOrderNode top;

    public CompletedOrderStack(){
        this.top = null;
    }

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

    public CompletedOrderRecord peek(){
        if (top == null) {
            return null;
        }
        return top.record;
    }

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

    public int findsize(){
        CompletedOrderNode temp = top;
        int count = 0;
        while (temp != null){
            count++;
            temp = temp.next;
        }
        return count;
    }
}












