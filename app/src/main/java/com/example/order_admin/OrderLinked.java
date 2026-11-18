package com.example.order_admin;

public class OrderLinked {

    OrderNode head;
    OrderNode tail;

    public OrderLinked(){
        head = null;
        tail = null;
    }

    // adding item to linked list
    public void add(String name , String food , String extra){
        OrderNode newOrder = new OrderNode(name,food,extra);

        if (head == null){
            head = newOrder;
            tail = newOrder;
            return;
        }
        else {
            newOrder.prev = tail;
            tail.next = newOrder;
            tail = newOrder;
        }
    }
    // adding item to linked list if extra do not used
    public void add(String name , String food){
        OrderNode newOrder = new OrderNode(name,food);

        if (head == null){
            head = newOrder;
            tail = newOrder;
            return;
        }
        else {
            newOrder.prev = tail;
            tail.next = newOrder;
            tail = newOrder;
        }
    }

    // removing item in linked list
    public void remove(String item){
        OrderNode temp  = head;

        if (temp == null){
            return;
        }
        while(temp.next != null){
            if (temp.name == item){
                temp.next.prev = temp.prev;
                temp.prev.next = temp.next;
                return;
            }

            temp = temp .next;
        }
    }



}
