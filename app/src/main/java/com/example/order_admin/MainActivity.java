package com.example.order_admin;

import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.order_admin.databinding.ActivityMainBinding;

import com.example.order_admin.linkedList.Order;
import com.example.order_admin.linkedList.OrderList;
import com.example.order_admin.queue.FoodQueue;
import com.example.order_admin.queue.FoodRequest;
import com.example.order_admin.sortingAlgorithm.RestaurantSystem;
import com.example.order_admin.stack.CompletedOrderRecord;
import com.example.order_admin.stack.CompletedOrderStack;

public class MainActivity extends AppCompatActivity {
    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        View view = binding.getRoot();
        setContentView(view);

        ViewCompat.setOnApplyWindowInsetsListener(binding.recyclerViewMain, (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        // initialize list and adding item to list
        OrderList list = new OrderList();
        FoodQueue queue = new FoodQueue();
        long now = System.currentTimeMillis();

        /*
        System.out.println("=== 1) Add 5 orders ===");
        list.addOrder(new Order(101, "Ali", 1, 2, now));
        list.addOrder(new Order(102, "Ayse", 2, 4, now + 1000));
        list.addOrder(new Order(103, "Mehmet", 3, 1, now + 2000));
        list.addOrder(new Order(104, "Zeynep", 4, 3, now + 3000));
        list.addOrder(new Order(105, "Can", 5, 5, now + 4000));
        list.printList();

        System.out.println("\n=== 2) Remove order 103 ===");
        list.removeOrder(103);
        list.printList();

        System.out.println("\n=== 3) Search order 104 ===");
        list.findOrder(101);


        System.out.println("\n=== 4) Final list ===");
        list.printList();
        */
        /*
        System.out.println("\n===== TASK 2: FOOD QUEUE =====");

        System.out.println("=== 1) Add 8 requests ===");
        queue.enqueue(new FoodRequest(101, 2, now));
        queue.enqueue(new FoodRequest(102, 1, now + 1000));
        queue.enqueue(new FoodRequest(103, 4, now + 2000));
        queue.enqueue(new FoodRequest(104, 3, now + 3000));
        queue.enqueue(new FoodRequest(105, 5, now + 4000));
        queue.enqueue(new FoodRequest(106, 2, now + 5000));
        queue.enqueue(new FoodRequest(107, 1, now + 6000));
        queue.enqueue(new FoodRequest(108, 3, now + 7000));

        System.out.println("\n=== 2) Queue before processing ===");
        queue.printQueue();
        System.out.println("Size: " + queue.size());

        System.out.println("\n=== 3) Process (dequeue) 3 requests ===");

        for (int i = 0; i < 3; i++) {;

            FoodRequest temp = queue.dequeue();

            if (temp != null) {
                System.out.printf("Order Id -> %d || Food Request Count -> %d || Request Time -> %d \n"
                        ,temp.orderId,temp.foodRequestCount,temp.requestTime);
            }
        }


        System.out.println("\n=== 4) Remaining queue ===");
        queue.printQueue();
        System.out.println("Size: " + queue.size());

        */
        /*
        CompletedOrderStack stack = new CompletedOrderStack();

        System.out.println("\n===== TASK 3: COMPLETED ORDER STACK =====");

        System.out.println("=== 1) Add 5 completed order records ===");
        stack.push(new CompletedOrderRecord(101, "Ali", now));
        stack.push(new CompletedOrderRecord(102, "Ayse", now + 1000));
        stack.push(new CompletedOrderRecord(103, "Mehmet", now + 2000));
        stack.push(new CompletedOrderRecord(104, "Zeynep", now + 3000));
        stack.push(new CompletedOrderRecord(105, "Can", now + 4000));

        System.out.println("\n=== 2) Stack before processing ===");
        stack.printStack();

        System.out.println("\n=== 3) Peek top record ===");

        CompletedOrderRecord topRecord = stack.peek();

        if (topRecord != null) {
            System.out.printf("Order Id -> %d \nCustomer Name -> %s \nCompletion Time -> %d \n",
                    topRecord.orderId, topRecord.customerName, topRecord.completionTime);
        }

        System.out.println("\n=== 4) Process (pop) 2 records ===");
        for (int i = 0; i < 2; i++) {

            CompletedOrderRecord temp = stack.pop();

            if (temp != null) {
                System.out.printf("Order Id : %d || Customer Name : %s || Completion Time : %d \n",
                        temp.orderId, temp.customerName, temp.completionTime);
            }
        }

        System.out.println("\n=== 5) Remaining stack ===");
        stack.printStack();
        */

        CompletedOrderStack stack = new CompletedOrderStack();
        RestaurantSystem system = new RestaurantSystem(list, queue, stack);

        System.out.println("\n===== TASK 4: INTEGRATED RESTAURANT SYSTEM =====");

        System.out.println("=== 1) Add 10 orders (mixed orderTime) ===");
        system.addOrder(new Order(101, "Ali", 1, 2, now + 5000));
        system.addOrder(new Order(102, "Ayse", 2, 4, now + 1000));
        system.addOrder(new Order(103, "Mehmet", 3, 1, now + 8000));
        system.addOrder(new Order(104, "Zeynep", 4, 3, now + 3000));
        system.addOrder(new Order(105, "Can", 5, 5, now + 9000));
        system.addOrder(new Order(106, "Ece", 6, 2, now + 2000));
        system.addOrder(new Order(107, "Burak", 7, 3, now + 7000));
        system.addOrder(new Order(108, "Deniz", 8, 1, now));
        system.addOrder(new Order(109, "Emre", 9, 4, now + 6000));
        system.addOrder(new Order(110, "Selin", 10, 2, now + 4000));

        System.out.println("\n=== 2) Add 5 food requests ===");
        system.addFoodRequest(new FoodRequest(101, 2, now));
        system.addFoodRequest(new FoodRequest(102, 4, now + 1000));
        system.addFoodRequest(new FoodRequest(103, 1, now + 2000));
        system.addFoodRequest(new FoodRequest(104, 3, now + 3000));
        system.addFoodRequest(new FoodRequest(105, 5, now + 4000));

        System.out.println("\n=== 3) Add 2 completed order records ===");
        system.addCompletedOrder(new CompletedOrderRecord(99, "Ahmet", now - 2000));
        system.addCompletedOrder(new CompletedOrderRecord(100, "Fatma", now - 1000));

        System.out.println("\n=== 4) Process 4 food requests ===");
        for (int i = 0; i < 4; i++) {
            system.processFoodRequest();
        }

        System.out.println("\n=== 5) Final system state (before sorting) ===");
        system.printSystemState();

        System.out.println("\n=== 6) Remaining orders sorted by waiting time ===");
        system.sortOrdersByWaitingTime();
        list.printList();

        // connect activityMain with adapter class
        binding.recyclerViewMain.setLayoutManager(new LinearLayoutManager(this));
        MainRecyclerAdapter MainRecyclerAdapter = new MainRecyclerAdapter(list);
        binding.recyclerViewMain.setAdapter(MainRecyclerAdapter);

    }
}