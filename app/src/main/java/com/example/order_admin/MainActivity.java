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
        OrderLinked orderList = new OrderLinked();

        orderList.add("A-5", "Margherita Pizza", "Extra mozzarella, thin crust");
        orderList.add("A-5", "Iced Cola");
        orderList.add("B-2", "Cheeseburger", "No onions, no pickles");
        orderList.add("B-2", "French Fries", "Ketchup and mayo on the side");
        orderList.add("C-1", "Grilled Chicken Caesar Salad", "Extra parmesan");
        orderList.add("C-1", "Mushroom Risotto");
        orderList.add("C-1", "Sparkling Water");
        orderList.add("Patio-4", "Iced Americano", "Oat milk");
        orderList.add("Patio-4", "New York Cheesecake");
        orderList.add("VIP-1", "Ribeye Steak", "Medium rare, peppercorn sauce");
        orderList.add("VIP-1", "Garlic Bread", "Extra crispy");
        orderList.add("A-1", "Club Sandwich");


        // connect activityMain with adapter class
        binding.recyclerViewMain.setLayoutManager(new LinearLayoutManager(this));
        MainRecyclerAdapter MainRecyclerAdapter = new MainRecyclerAdapter(orderList);
        binding.recyclerViewMain.setAdapter(MainRecyclerAdapter);

    }
}