## Task -2- 

# -1- Why is a Queue suitable for Order requests?

A Queue is suitable for food requests because it uses the first in, first out rule, which is important for restaurants. When you send requests to the kitchen, it starts with the one that came first. The queue is also suitable for this task because the dequeue operation deletes the head, and enqueue adds an item to the tail. It is efficient because both operations are O(1). Since the queue has a tail, enqueue does not need to search the whole list. For example, in my test I added eight requests and processed three of them. The requests 101, 102 and 103 were removed in order, and 104 became the next one. This is fair for customers because everyone gets their food in the order they asked for it.

# -2- What problems could occur if a Stack were used?

If we use a stack for requests, a person who orders first waits longer than a person who orders last, because a stack adds items to the top and uses the last in, first out rule. If your restaurant is too busy, the first customer can wait for hours, and maybe the order will never be prepared. This problem is called starvation. New requests always go on top, so the old ones stay at the bottom. As a result, customers can get angry and leave, and the restaurant can lose money and its good reputation.