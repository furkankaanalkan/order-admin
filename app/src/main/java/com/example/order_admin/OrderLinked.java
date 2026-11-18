package com.example.order_admin;

public class OrderLinked {

    OrderNode head;
    OrderNode tail;

    public OrderLinked(){
        head = null;
        tail = null;
    }

    // adding item to linked list
    public void add(String TableCode , String food , String extra){
        OrderNode newOrder = new OrderNode(TableCode,food,extra);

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
    public void add(String TableCode , String food){
        OrderNode newOrder = new OrderNode(TableCode,food);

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
            if (temp.TableCode == item){
                temp.next.prev = temp.prev;
                temp.prev.next = temp.next;
                return;
            }

            temp = temp .next;
        }
    }

    public String findPosition(int position){
        OrderNode temp = head;
        int count = 0;
        while (temp != null){
            if (count == position){
                return temp.TableCode;
            }
            count++;
            temp = temp.next;
        }
        return "\0";
    }

    public int findSize(){
        OrderNode temp = head;
        int count = 0;
        while (temp != null){
            count++;
            temp = temp.next;
        }
        return count;
    }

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
