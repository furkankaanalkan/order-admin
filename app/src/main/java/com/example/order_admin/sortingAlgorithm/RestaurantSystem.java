package com.example.order_admin.sortingAlgorithm;

import com.example.order_admin.linkedList.Order;
import com.example.order_admin.linkedList.OrderList;

import com.example.order_admin.linkedList.OrderNode;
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

    // method to add new order to order list
    public void addOrder(Order order){
        orderList.addOrder(order);
        return;
    }

    // method to add new food request to queue
    public void addFoodRequest(FoodRequest request){
        foodQueue.enqueue(request);
        return;
    }

    // method to add completed order to stack
    public void addCompletedOrder(CompletedOrderRecord record){
        completedStack.push(record);
        return;
    }


    // method to take first request from queue, add it to stack and delete from order list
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

    /*   <-- Exchange Sort --> */
    // method to sort orders by waiting time (oldest order first)
    public void sortOrdersByWaitingTime(){

        for(OrderNode i = orderList.getHead(); i != null ;i = i.next){
            for (OrderNode j = i.next ; j != null ; j = j.next){
                if (i.order.orderTime > j.order.orderTime){
                    Order temp = i.order;
                    i.order = j.order;
                    j.order = temp;
                }
            }
        }
    }

    // method to print order list, food queue and completed stack
    public void printSystemState() {
        System.out.println("<-- Active Orders -->");
        orderList.printList();

        System.out.println("<-- Food Queue -->");
        foodQueue.printQueue();

        System.out.println("<-- Completed Orders (Stack) -->");
        completedStack.printStack();
    }


}













