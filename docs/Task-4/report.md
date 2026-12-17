# Task 4 – Analysis Questions

## 1. Why did I choose Exchange Sort for sorting orders by waiting time?

I chose Exchange Sort because it works directly on my singly linked list and is simple to implement from scratch without using any built-in sorting libraries. In a singly linked list, nodes only keep a next reference and cannot be accessed by index, which makes algorithms that depend on random access or backward movement harder to write. With Exchange Sort, I only need two node pointers, i and j, starting from the head of OrderList. The outer pointer i stays on the current node while the inner pointer j walks through the remaining nodes after it. Whenever i.order.orderTime is greater than j.order.orderTime, meaning the order at j arrived earlier and has waited longer, I swap them.

Another reason I chose this algorithm is that I only swap the Order references inside the nodes using a temporary Order variable instead of rewiring the next links. This keeps the head and tail pointers safe and avoids bugs when adding or removing orders later. It also requires no extra array or copied list, so it fits cleanly into the existing RestaurantSystem design. Although faster algorithms like Merge Sort are better for huge datasets, the number of active orders in a restaurant at the same time is usually small, so simplicity and clean code are more practical here.

## 2. What is the time complexity of Exchange Sort?

The time complexity of Exchange Sort is O(n²) in the best, average, and worst cases. The outer loop runs through every node in the list, and for each position, the inner loop checks all nodes after it. In total, the algorithm always makes n(n-1)/2 comparisons. Unlike an optimized Bubble Sort with a swapped flag, my implementation has no early exit, so even if the orders are already sorted by waiting time, both loops still finish. In the best case, no swaps happen, and in the worst case (reverse order), up to n(n-1)/2 swaps happen, but the total time remains O(n²). The space complexity is O(1) because it sorts in place using only a temporary Order variable and two pointers.
