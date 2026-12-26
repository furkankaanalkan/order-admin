package com.example.order_admin.linkedList;

public class OrderList {

    private OrderNode head;
    private OrderNode tail;

    public OrderList(){
        head = null;
        tail = null;
    }

    // method to get head in linked List
    public OrderNode getHead() {
        return head;
    }

    // method to get tail in Linked List
    public OrderNode getTail() {
        return tail;
    }

    // method to add new item to linked List
    public void addOrder(Order o){
        OrderNode newNode = new OrderNode(o);
        if (head == null){
            head = newNode;
            tail = newNode;
            return;
        }
        else {
            tail.next = newNode;
            tail = newNode;
        }
    }

    // method to delete item in linked list
    public void removeOrder(int id){
        OrderNode temp  = head;

        if (head == null){
            return;
        }
        if (head.order.orderId == id){
            head = head.next;
            if (head == null){
                tail = null;
            }
            return;
        }
        while(temp.next != null){
            if (temp.next.order.orderId == id){
                if (temp.next == tail){
                    tail = temp;
                }
                temp.next = temp.next.next;
                return;
            }
            temp = temp.next;
        }
    }

    // method to find object in Linked List with given id
    public Order findOrder(int id){
        OrderNode temp  = head;
        if (temp == null){
            return null;
        }
        while(temp != null){
            if (temp.order.orderId == id){
                System.out.println("<-- information -->");
                System.out.printf("Order ID : %d \n", temp.order.orderId);
                System.out.printf("Customer Name : %s \n", temp.order.customerName);
                System.out.printf("Table Number : %d \n", temp.order.tableNumber);
                System.out.printf("item Count : %d \n", temp.order.itemCount);
                System.out.printf("Order Time : %d \n", temp.order.orderTime);

                return temp.order;
            }
            temp = temp .next;
        }
        System.out.println("Order not found");
        return null;
    }

    // method to print all object in linked list
    public void printList (){
        OrderNode temp  = head;

        if (temp == null){
            return;
        }
        else {
            System.out.println("<-- list -->");
            while (temp != null) {

                System.out.printf("Order ID : %d || Customer Name : %s || Table Number : %d || item Count : %d || Order Time : %d \n"
                        , temp.order.orderId, temp.order.customerName, temp.order.tableNumber, temp.order.itemCount, temp.order.orderTime);

                temp = temp.next;
            }
        }
    }

    // method to find size of linked list
    public int findSize(){
        OrderNode temp = head;
        int count = 0;
        while (temp != null){
            count++;
            temp = temp.next;
        }
        return count;
    }

    /* these are for the adapters */

    // method to find order id at given position for adapter
    public int findPosition(int position){
        OrderNode temp = head;
        int count = 0;
        while (temp != null){
            if (count == position){
                return temp.order.orderId;
            }
            count++;
            temp = temp.next;
        }
        return -1;
    }

    // method to given object to selected position
    public OrderNode onPositionObject(int position){
        OrderNode temp = head;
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





}
