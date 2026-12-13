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
        long now = System.currentTimeMillis();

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

        // connect activityMain with adapter class
        binding.recyclerViewMain.setLayoutManager(new LinearLayoutManager(this));
        MainRecyclerAdapter MainRecyclerAdapter = new MainRecyclerAdapter(list);
        binding.recyclerViewMain.setAdapter(MainRecyclerAdapter);

    }
}