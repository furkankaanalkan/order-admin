package com.example.order_admin;

public class OrderNode {
    String tableCode;
    String food;
    String extra;
    OrderNode next;
    OrderNode prev;

    public OrderNode (String tableCode , String food , String extra){

        this.tableCode = tableCode;
        this.food = food;
        this.extra = extra;
        this.next = null;
        this.prev = null;

    }

    public OrderNode (String tableCode, String food){

        this.tableCode = tableCode;
        this.food = food;
        this.next = null;
        this.prev = null;

    }
}
