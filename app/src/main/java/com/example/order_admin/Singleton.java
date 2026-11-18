package com.example.order_admin;


import java.util.ArrayList;

public class Singleton {

    private OrderNode selectedOrderList;
    private static Singleton singleton;

    private Singleton() {

    }

    public OrderNode getSelectedOrderList(){
        return selectedOrderList;
    }
    public void setSelectedOrderList(OrderNode selectedOrderList){
        this.selectedOrderList = selectedOrderList;
    }

    public static Singleton getInstance() {
        if (singleton == null) {
            singleton = new Singleton();
        }

        return singleton;

    }

}