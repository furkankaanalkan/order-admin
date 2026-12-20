package com.example.order_admin;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.order_admin.databinding.ActivityOrderDetailsBinding;
import com.example.order_admin.linkedList.OrderList;
import com.example.order_admin.linkedList.OrderNode;
import com.example.order_admin.queue.FoodRequest;
import com.example.order_admin.sortingAlgorithm.RestaurantSystem;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class OrderDetailsActivity extends AppCompatActivity {

    private ActivityOrderDetailsBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

        binding = ActivityOrderDetailsBinding.inflate(getLayoutInflater());
        View view = binding.getRoot();
        setContentView(view);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        OrderNode order = Singleton.getInstance().getSelectedOrderNode();

        SimpleDateFormat sdf = new SimpleDateFormat("HH:mm:ss", Locale.getDefault());
        String formattedTime = sdf.format(new Date(order.order.orderTime));


        binding.orderId.setText(String.valueOf(order.order.orderId));
        binding.customerName.setText(String.valueOf(order.order.customerName));
        binding.tableNumber.setText(String.valueOf(order.order.tableNumber));
        binding.itemCount.setText(String.valueOf(order.order.itemCount));
        binding.orderTime.setText(formattedTime);

    };

    public void backToHome(View view){
        finish();
    }


    public void sendToKitchen(View view){
        Singleton singleton = Singleton.getInstance();
        RestaurantSystem system = singleton.getSelectedSystem();
        OrderNode order = singleton.getSelectedOrderNode();

        system.addFoodRequest(new FoodRequest(order.order.orderId,order.order.itemCount,System.currentTimeMillis()));

        finish();
    }

    public void deleteOrder(View view){
        Singleton singleton = Singleton.getInstance();

        OrderNode order = singleton.getSelectedOrderNode();
        OrderList list = singleton.getSelectedList();

        list.removeOrder(order.order.orderId);
        finish();

        /*
        Intent intent = new Intent(this,MainActivity.class);
        startActivity(intent);
        */
    }


}







