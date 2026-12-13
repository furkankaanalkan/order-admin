package com.example.order_admin;

import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.order_admin.databinding.ActivityMainBinding;
import com.example.order_admin.databinding.ActivityOrderDetailsBinding;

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

        OrderNode order = Singleton.getInstance().getSelectedOrderList();

        /*
        binding.textView.setText(String.valueOf(order.order.orderId));
        binding.textView2.setText(String.valueOf(order.order.customerName));
        binding.textView3.setText(String.valueOf(order.order.tableNumber));
        binding.textView3.setText(String.valueOf(order.order.itemCount));
        binding.textView3.setText(String.valueOf(order.order.orderTime));
        */



    };


}