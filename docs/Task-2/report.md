# Task 2 – Analysis Questions

## 1. Why is a Queue suitable for Order requests?

A queue is the most suitable data structure for managing food preparation requests because it follows the FIFO (First-In, First-Out) principle. In a real restaurant kitchen, customer orders must be prepared in the exact order they are received. When a new food request arrives, it is added to the back (tail) of the queue using the enqueue operation, and the kitchen staff always processes the earliest request from the front (head) using the dequeue operation. This guarantees fairness so that customers who ordered first are served first. Using a linked list to implement the queue is also advantageous because the number of active requests changes continuously during busy and quiet hours, allowing the queue to grow and shrink dynamically in O(1) time without a fixed capacity limit.

## 2. What problems could occur if a Stack were used?

If a Stack were used instead of a Queue, food preparation would follow the LIFO (Last-In, First-Out) principle, which would cause serious operational problems in a restaurant. The most recent food request pushed onto the top of the stack would always be prepared first, while older requests at the bottom would be repeatedly delayed. During busy periods when new orders arrive continuously, earlier orders could remain stuck at the bottom of the stack for a very long time (starvation). Customers who arrived first would wait the longest and receive cold or late service, leading to unfairness, confusion in the kitchen, and severe customer dissatisfaction.
