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
    RestaurantSystem system;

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
        CompletedOrderStack stack = new CompletedOrderStack();

        long now = System.currentTimeMillis();

        system = new RestaurantSystem(list, queue, stack);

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

        system.addFoodRequest(new FoodRequest(101, 2, now));
        system.addFoodRequest(new FoodRequest(102, 4, now + 1000));
        system.addFoodRequest(new FoodRequest(103, 1, now + 2000));
        system.addFoodRequest(new FoodRequest(104, 3, now + 3000));
        system.addFoodRequest(new FoodRequest(105, 5, now + 4000));

        system.addCompletedOrder(new CompletedOrderRecord(99, "Ahmet", now - 2000));
        system.addCompletedOrder(new CompletedOrderRecord(100, "Fatma", now - 1000));


        for (int i = 0; i < 4; i++) {
            system.processFoodRequest();
        }


        // connect activityMain with adapter class
        binding.recyclerViewMain.setLayoutManager(new LinearLayoutManager(this));
        MainRecyclerAdapter MainRecyclerAdapter = new MainRecyclerAdapter(list);
        binding.recyclerViewMain.setAdapter(MainRecyclerAdapter);

    }

    public void sort(View view){
        system.sortOrdersByWaitingTime();
    }











}