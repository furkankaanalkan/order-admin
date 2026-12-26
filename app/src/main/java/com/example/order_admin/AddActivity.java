package com.example.order_admin;

import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.order_admin.databinding.ActivityAddBinding;
import com.example.order_admin.linkedList.Order;
import com.example.order_admin.linkedList.OrderList;

public class AddActivity extends AppCompatActivity {

    private ActivityAddBinding binding;
    OrderList list;

    // when activity open program create method
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

        // activity access its own xml
        binding = ActivityAddBinding.inflate(getLayoutInflater());
        View view = binding.getRoot();
        setContentView(view);


        ViewCompat.setOnApplyWindowInsetsListener(binding.main, (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Singleton singleton = Singleton.getInstance();
        list = singleton.getSelectedList();
    }

    // destroy the activity and come back the previous activity
    public void backToHome(View view){
        finish();
    }

    // if every input is valid and enter correctly . Add new order to the linked list
    public void addOrder(View view){
        try{
            String orderId = binding.orderIdInput.getText().toString().trim();
            String customerName = binding.customerNameInput.getText().toString().trim();
            String tableNumber = binding.tableNumberInput.getText().toString().trim();
            String itemCount = binding.itemCountInput.getText().toString().trim();
            long now = System.currentTimeMillis();

            if (orderId.isEmpty() || customerName.isEmpty() || tableNumber.isEmpty() || itemCount.isEmpty() ){
                Toast.makeText(this, "Please fill all spaces", Toast.LENGTH_SHORT).show();
                return;
            }

            Order tempOrder = new Order(Integer.valueOf(orderId),customerName,Integer.valueOf(tableNumber),Integer.valueOf(itemCount),now);

            if (list.findOrder(tempOrder.orderId) == null){

                list.addOrder(tempOrder);
                finish();
                return;
            }
            else {
                Toast.makeText(this, "Please enter different id ", Toast.LENGTH_SHORT).show();
            }
        }
        catch (Exception e) {
            Toast.makeText(this, "please fill correctly", Toast.LENGTH_SHORT).show();
        }

    }









}