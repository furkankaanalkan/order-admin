package com.example.order_admin;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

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
import com.example.order_admin.queue.FoodRequestNode;
import com.example.order_admin.sortingAlgorithm.RestaurantSystem;
import com.example.order_admin.stack.CompletedOrderNode;
import com.example.order_admin.stack.CompletedOrderRecord;
import com.example.order_admin.stack.CompletedOrderStack;

public class MainActivity extends AppCompatActivity {
    private ActivityMainBinding binding;
    MainLinkedAdapter mainLinkedAdapter;
    MainQueueAdapter mainQueueAdapter;
    MainStackAdapter mainStackAdapter;
    RestaurantSystem system;

    // when activity open program create method
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        View view = binding.getRoot();
        setContentView(view);

        ViewCompat.setOnApplyWindowInsetsListener(binding.main, (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        binding.indicatorActive.setVisibility(View.VISIBLE);
        binding.indicatorQueue.setVisibility(View.INVISIBLE);
        binding.indicatorCompleted.setVisibility(View.INVISIBLE);

        binding.tabActiveText.setTextColor(Color.parseColor("#1D4ED8"));
        binding.tabQueueText.setTextColor(Color.parseColor("#9CA3AF"));
        binding.tabCompletedText.setTextColor(Color.parseColor("#9CA3AF"));



        // initialize list and adding item to list
        OrderList list = new OrderList();
        FoodQueue queue = new FoodQueue();
        CompletedOrderStack stack = new CompletedOrderStack();

        CompletedOrderStack deletedStack = new CompletedOrderStack();
        Singleton.getInstance().setDeletedList(deletedStack);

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



        Singleton singleton = Singleton.getInstance();
        singleton.setSelectedSystem(system);
        singleton.setSelectedList(list);
        singleton.setSelectedQueue(queue);
        singleton.setSelectedCompletedOrderStack(stack);


        // connect activityMain with adapter class
        binding.recyclerViewMain.setLayoutManager(new LinearLayoutManager(this));

        mainLinkedAdapter = new MainLinkedAdapter(list);
        mainQueueAdapter = new MainQueueAdapter(queue);
        mainStackAdapter = new MainStackAdapter(stack);

        binding.recyclerViewMain.setAdapter(mainLinkedAdapter);


    }

    // When a new activity opens, the previous one waits in the background. When you return to it with finish(), onResume() runs and gives ui
    @Override
    protected void onResume() {
        super.onResume();
        Singleton singleton = Singleton.getInstance();

        binding.activeCount.setText(String.valueOf(singleton.getSelectedList().findSize()));
        binding.queueCount.setText(String.valueOf(singleton.getSelectedQueue().size()));
        binding.completedCount.setText(String.valueOf(singleton.getSelectedCompletedOrderStack().findsize()));

        if (mainLinkedAdapter != null) {
            mainLinkedAdapter.notifyDataSetChanged();
        }
        if (mainQueueAdapter != null) {
            mainQueueAdapter.notifyDataSetChanged();
        }
        if (mainStackAdapter != null) {
            mainStackAdapter.notifyDataSetChanged();
        }

    }

    // button to use sorting method on ui
    public void sort(View view){
        system.sortOrdersByWaitingTime();
        mainLinkedAdapter.notifyDataSetChanged();
    }
    // button to find an order or stack element by entered id
    public void search(View view){
        OrderList tempList = new OrderList();
        CompletedOrderStack tempStack = new CompletedOrderStack();
        Singleton singleton = Singleton.getInstance();
        OrderList list = singleton.getSelectedList();
        CompletedOrderStack completedOrderStack = singleton.getSelectedCompletedOrderStack();

        String editText = binding.searchOrderId.getText().toString().trim();

        try {
            if (editText.isEmpty()){
                mainLinkedAdapter = new MainLinkedAdapter(list);
                binding.recyclerViewMain.setAdapter(mainLinkedAdapter);
                return;
            }

            if (list.findOrder(Integer.valueOf(editText)) == null && completedOrderStack.findObject(Integer.valueOf(editText)) == null){
                Toast.makeText(this, "Order Not Found", Toast.LENGTH_SHORT).show();
                mainLinkedAdapter = new MainLinkedAdapter(list);
                binding.recyclerViewMain.setAdapter(mainLinkedAdapter);
                return;
            }
        }
        catch (NumberFormatException e){
            Toast.makeText(this, "Too Long", Toast.LENGTH_SHORT).show();
            return;
        }

        if (list.findOrder(Integer.valueOf(editText)) != null){
            Order order =  list.findOrder(Integer.valueOf(editText));

            tempList.addOrder(order);

            mainLinkedAdapter = new MainLinkedAdapter(tempList);
            binding.recyclerViewMain.setAdapter(mainLinkedAdapter);
            mainLinkedAdapter.notifyDataSetChanged();

        }
        else{
            CompletedOrderNode stack = completedOrderStack.findObject(Integer.valueOf(editText));
            tempStack.push(stack.record);

            mainStackAdapter = new MainStackAdapter(tempStack);
            binding.recyclerViewMain.setAdapter(mainStackAdapter);
            mainStackAdapter.notifyDataSetChanged();
        }


    }


    // when click active tab , it runs open active tab . Chance active tab color to the blue and chance other to gray
    public void tornOnActive(View view){
        Singleton singleton = Singleton.getInstance();
        OrderList list = singleton.getSelectedList();

        binding.indicatorActive.setVisibility(View.VISIBLE);
        binding.indicatorQueue.setVisibility(View.INVISIBLE);
        binding.indicatorCompleted.setVisibility(View.INVISIBLE);
        binding.btnFinishQueue.setVisibility(View.GONE);

        binding.btnSort.setVisibility(View.VISIBLE);

        binding.tabActiveText.setTextColor(Color.parseColor("#1D4ED8"));
        binding.tabQueueText.setTextColor(Color.parseColor("#9CA3AF"));
        binding.tabCompletedText.setTextColor(Color.parseColor("#9CA3AF"));

        mainLinkedAdapter = new MainLinkedAdapter(list);
        binding.recyclerViewMain.setAdapter(mainLinkedAdapter);
        mainLinkedAdapter.notifyDataSetChanged();


    }

    // when click queue tab , it runs open queue tab . Chance queue tab color to the orange and chance other to gray
    public void turnOnQueue(View view){
        Singleton singleton = Singleton.getInstance();
        FoodQueue queue = singleton.getSelectedQueue();

        binding.btnFinishQueue.setVisibility(View.VISIBLE);
        binding.indicatorActive.setVisibility(View.INVISIBLE);
        binding.indicatorQueue.setVisibility(View.VISIBLE);
        binding.indicatorCompleted.setVisibility(View.INVISIBLE);

        binding.btnSort.setVisibility(View.GONE);

        binding.tabActiveText.setTextColor(Color.parseColor("#9CA3AF"));
        binding.tabQueueText.setTextColor(Color.parseColor("#B45309"));
        binding.tabCompletedText.setTextColor(Color.parseColor("#9CA3AF"));

        mainQueueAdapter = new MainQueueAdapter(queue);
        binding.recyclerViewMain.setAdapter(mainQueueAdapter);
        mainQueueAdapter.notifyDataSetChanged();
    }

    // when click stack tab , it runs open stack tab . Chance stack tab color to the green and chance other to gray
    public void turnOnStack(View view){
        Singleton singleton = Singleton.getInstance();
        CompletedOrderStack stack = singleton.getSelectedCompletedOrderStack();

        binding.btnFinishQueue.setVisibility(View.GONE);
        binding.indicatorActive.setVisibility(View.INVISIBLE);
        binding.indicatorQueue.setVisibility(View.INVISIBLE);
        binding.indicatorCompleted.setVisibility(View.VISIBLE);

        binding.btnSort.setVisibility(View.GONE);

        binding.tabActiveText.setTextColor(Color.parseColor("#9CA3AF"));
        binding.tabQueueText.setTextColor(Color.parseColor("#9CA3AF"));
        binding.tabCompletedText.setTextColor(Color.parseColor("#047857"));

        mainStackAdapter = new MainStackAdapter(stack);
        binding.recyclerViewMain.setAdapter(mainStackAdapter);
        mainStackAdapter.notifyDataSetChanged();

    }

    // button to create addActivity and runs it
    public void addButon(View view){
        Intent intent = new Intent(this,AddActivity.class);
        startActivity(intent);
    }

    // button to take first request from FoodQueue, add it to CompletedOrderStack and delete it from OrderList
    public void queueFinishButton(View view){
        Singleton singleton = Singleton.getInstance();
        FoodQueue queue = singleton.getSelectedQueue();
        OrderList orderList = singleton.getSelectedList();
        FoodRequest temp = queue.dequeue();
        long now = System.currentTimeMillis();

        if (temp == null){
            return;
        }

        system.addCompletedOrder(new CompletedOrderRecord(temp.orderId,orderList.findOrder(temp.orderId).customerName,now));
        orderList.removeOrder(temp.orderId);

        binding.activeCount.setText(String.valueOf(singleton.getSelectedList().findSize()));
        binding.queueCount.setText(String.valueOf(singleton.getSelectedQueue().size()));
        binding.completedCount.setText(String.valueOf(singleton.getSelectedCompletedOrderStack().findsize()));



        mainQueueAdapter.notifyDataSetChanged();
        mainStackAdapter.notifyDataSetChanged();

    }











}