## Task -3-

# -1- Why is a Stack suitable for completed drop/undo records?

A Stack is suitable for completed or undo records because it adds an item to the top of the list when you finish an order, and pop takes the item from the top. If you want to undo your record, it will be on the top, so you can easily pop it. A Stack uses the last in, first out rule. The push, pop and peek operations are O(1) because they only work with the top node. We can also use peek to see the last record without deleting it. For example, in my test I added five records and popped two of them. The records 105 and 104 were removed, and 103 became the new top.

# -2- What would happen if a Queue were used instead?

If you use a queue instead of a stack, you will see two problems on your way. First, if you undo a record, the first record will return to you, because a queue uses the first in, first out rule. Second, if you want to undo your last record, you have to remove all the records before it. This takes O(n) time, and you must add them back in the same order, which is extra work. In a busy restaurant there can be many completed orders, so this would be slow and could cause mistakes. So a stack is perfect for this job.