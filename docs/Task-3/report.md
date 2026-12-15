# Task 3 – Analysis Questions

## 1. Why is a Stack suitable for completed drop/undo records?

In a restaurant, staff often need to check the most recently completed orders or undo a mistake if an order was marked as completed too early. A stack is suitable for this because it follows the LIFO (Last-In, First-Out) rule. The last record added to the stack is always at the top, so it is the first one accessed or removed. In my implementation, the stack keeps a top reference using a linked list. When a completed order is added with push, I create a new node and place it at the top in O(1) time. If I need to inspect the latest record without removing it, peek returns top.record in O(1) time. If an undo action is needed, pop removes and returns the most recent record in O(1) time. Because it uses a linked list, the stack can also grow and shrink dynamically without a fixed size.

## 2. What would happen if a Queue were used instead?

If a queue were used instead of a stack, the records would follow the FIFO (First-In, First-Out) rule. New completed records would be added to the tail, while removals would happen from the head. This creates a big problem for undo operations and checking recent history. To undo or remove the most recently completed order, the system would first have to remove all the older records from the beginning of the shift. Accessing the latest record would take O(n) time instead of O(1), and the natural order of recent activity would be reversed.
