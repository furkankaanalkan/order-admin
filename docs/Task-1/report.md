## Task -1-

# -1- Explain the Big O complexity of addOrder, removeOrder, and findOrder.

In my Linked List, the time complexity of addOrder is O(1) because it does not have any while or for loop in it. If the list is empty, it makes the new node the head. Otherwise, it adds the new node to the end of the list. It has a tail, and the tail stores the last element in the list, so it does not search the whole list. It goes to the tail, adds the new element to the end and makes it the new tail, so its Big O is O(1). On the other hand, findOrder and removeOrder have one loop in them, so their Big O is O(n). However, if the order to be removed is at the head of the list, removeOrder is O(1), so O(n) is its worst case.

# -2- Explain why a Linked List can be useful for frequently changing active orders.

Linked Lists are useful because, firstly, you can delete an order from the list wherever you want. If you delete an element in the list, the previous node's pointer points to the next node, so your selected data is removed from the order list and the Java garbage collector deletes it. Secondly, its size can grow. It can add elements to the list without any fixed size limit, but it has a disadvantage: you can't access elements by index like in an array. You have to add functions if you want index logic in the linked list.