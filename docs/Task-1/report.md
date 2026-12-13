# Task 1 – Analysis Questions

## 1. Time complexity of addOrder, removeOrder and findOrder

addOrder is O(1). The list keeps both a head and a tail reference. When a new order arrives, I create a node and connect it after the tail. I do not need to walk through the list, so the time does not depend on the number of orders.

removeOrder is O(n). First, the method has to find the order with the given ID. If it is the first node, I only move the head, which is O(1). Otherwise, I walk through the list and check the next node each time. When I find it, I connect the previous node to the node after it. If the removed node is the tail, I also update the tail. In the worst case, the order is at the end or does not exist, so the whole list is visited.

findOrder is O(n). The search starts from the head and compares the IDs one by one. The best case is O(1) if the order is first, but the worst case is O(n).

## 2. Why is a Linked List useful for frequently changing active orders?

In a restaurant, active orders change all the time. New orders are added and others are completed or cancelled. A linked list can grow and shrink easily, so there is no fixed size. When an order is removed, only a reference changes and the other elements are not shifted, unlike in an array. The orders also stay in the order they arrived. The disadvantage is that searching is slow for very large lists, but the number of active orders in a restaurant is usually small.