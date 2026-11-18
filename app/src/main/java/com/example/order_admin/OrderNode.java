package com.example.order_admin;

public class OrderNode {
    String TableCode;
    String food;
    String extra;
    OrderNode next;
    OrderNode prev;

    public OrderNode (String TableCode , String food , String extra){

        this.TableCode = TableCode;
        this.food = food;
        this.extra = extra;
        this.next = null;
        this.prev = null;

    }

    public OrderNode (String TableCode, String food){

        this.TableCode = TableCode;
        this.food = food;
        this.next = null;
        this.prev = null;

    }
}
