package com.example.order_admin;

import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.order_admin.databinding.ActivityOrderDetailsBinding;
import com.example.order_admin.linkedList.Order;
import com.example.order_admin.linkedList.OrderList;
import com.example.order_admin.linkedList.OrderNode;
import com.example.order_admin.queue.FoodQueue;
import com.example.order_admin.queue.FoodRequest;
import com.example.order_admin.queue.FoodRequestNode;
import com.example.order_admin.sortingAlgorithm.RestaurantSystem;
import com.example.order_admin.stack.CompletedOrderNode;
import com.example.order_admin.stack.CompletedOrderRecord;
import com.example.order_admin.stack.CompletedOrderStack;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class OrderDetailsActivity extends AppCompatActivity {


    private ActivityOrderDetailsBinding binding;
    String source;


    // when activity open program create method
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

        source = getIntent().getStringExtra("source");

        OrderNode order = Singleton.getInstance().getSelectedOrderNode();
        FoodRequestNode foodRequestNode = Singleton.getInstance().getSelectedFootRequestNode();
        CompletedOrderNode completedOrderNode = Singleton.getInstance().getSelectedCompletedOrderNode();



        if (source.equals("active")){
            SimpleDateFormat sdf = new SimpleDateFormat("HH:mm:ss", Locale.getDefault());
            String formattedTime = sdf.format(new Date(order.order.orderTime));

            binding.btnSendToKitchen.setVisibility(View.VISIBLE);
            binding.btnCompleteOrder.setVisibility(View.GONE);
            binding.btnSendToKitchen.setText("Mutfağa İstek Gönder");

            binding.orderStatus.setText("Aktif Sipariş");
            binding.infoText.setText("Mutfağa gönderildiğinde bu sipariş için FIFO yemek kuyruğuna yeni bir hazırlık isteği eklenir.");
            binding.thirdHintBox.setText("Sipariş Saati");

            binding.orderId.setText(String.valueOf(order.order.orderId));
            binding.customerName.setText(String.valueOf(order.order.customerName));
            binding.tableNumber.setText(String.valueOf(order.order.tableNumber));
            binding.itemCount.setText(String.valueOf(order.order.itemCount));
            binding.orderTime.setText(formattedTime);
        }

        if (source.equals("queue")){
            SimpleDateFormat sdf = new SimpleDateFormat("HH:mm:ss", Locale.getDefault());

            binding.btnCompleteOrder.setVisibility(View.VISIBLE);
            binding.btnSendToKitchen.setVisibility(View.GONE);
            binding.orderBox1.setVisibility(View.GONE);
            binding.customerName.setVisibility(View.GONE);


            binding.btnCompleteOrder.setText("hızlı Bitir");
            binding.orderStatus.setText("Mutfak Kuyruğunda");
            binding.secondHintBox.setText("ürün İstek Sayısı");
            binding.infoText.setText("Bu sipariş FIFO yemek kuyruğunda hazırlanmayı bekliyor. Siparişler bitirip tamamlananlar yığınına (LIFO) ekleyebilirsiniz.");
            binding.thirdHintBox.setText("İstek Saati");

            binding.orderId.setText(String.valueOf(foodRequestNode.request.orderId));
            binding.itemCount.setText(String.valueOf(foodRequestNode.request.foodRequestCount));
            binding.orderTime.setText(sdf.format(new Date(foodRequestNode.request.requestTime)));
        }
        if (source.equals("stack")){
            CompletedOrderStack deletedStack = Singleton.getInstance().getDeletedList();

            SimpleDateFormat sdf = new SimpleDateFormat("HH:mm:ss", Locale.getDefault());

            binding.btnSendToKitchen.setVisibility(View.VISIBLE);
            binding.btnCompleteOrder.setVisibility(View.GONE);
            binding.btnSendToKitchen.setVisibility(View.GONE);
            binding.btnSendToKitchen.setText("Mutfağa geri gönder");
            binding.orderBox1.setVisibility(View.GONE);
            binding.orderBox2.setVisibility(View.GONE);


            binding.orderStatus.setText("Tamamlanan Sipariş");
            binding.infoText.setText("Bu sipariş tamamlandı ve LIFO geçmiş yığınına (Stack) kaydedildi. Sadece görüntülenebilir veya kayıttan silinebilir.");
            binding.thirdHintBox.setText("Tamamlanma Saati");

            if (deletedStack.findObject(completedOrderNode.record.orderId) == null ){
                binding.orderStatus.setText("Tamamlanan Sipariş");
                binding.infoText.setText("Bu sipariş tamamlandı ve LIFO geçmiş yığınına (Stack) kaydedildi. Sadece görüntülenebilir veya kayıttan silinebilir.");
                binding.thirdHintBox.setText("Tamamlanma Saati");
            }
            else {
                binding.orderStatus.setText("Silinen Sipariş");
                binding.infoText.setText("Bu sipariş silindi ve LIFO geçmiş yığınına (Stack) kaydedildi. Sadece görüntülenebilir veya kayıttan silinebilir.");
                binding.thirdHintBox.setText("silinme saati Saati");
            }
                binding.orderId.setText(String.valueOf(completedOrderNode.record.orderId));
                binding.customerName.setText(completedOrderNode.record.customerName);
                binding.orderTime.setText(sdf.format(new Date(completedOrderNode.record.completionTime)));

        }


    };

    // destroy the activity and come back the previous activity
    public void backToHome(View view){
        finish();
    }


    // button to add object to the foodQueue
    public void sendToKitchen(View view){
        Singleton singleton = Singleton.getInstance();
        RestaurantSystem system = singleton.getSelectedSystem();
        OrderNode order = singleton.getSelectedOrderNode();
        FoodQueue queue = singleton.getSelectedQueue();


        if (source.equals("active")){
            if(!queue.findFootRequest(order.order.orderId)){
                system.addFoodRequest(new FoodRequest(order.order.orderId,order.order.itemCount,System.currentTimeMillis() ));
                finish();
                return;
            }
            else {
                Toast.makeText(this, "zaten mutfakta",Toast.LENGTH_SHORT).show();
                finish();
                return;
            }
        }

        finish();
    }

    // button to add object to CompletedOrderStack and delete it from FoodQueue and OrderList without "first in first out" rule
    public void quickFinishOrder(View view){

        Singleton singleton = Singleton.getInstance();
        RestaurantSystem system = singleton.getSelectedSystem();
        OrderList orderList = singleton.getSelectedList();

        if (source.equals("queue")){
            FoodRequestNode foodRequestNode = singleton.getSelectedFootRequestNode();
            FoodQueue queue = singleton.getSelectedQueue();

            system.addCompletedOrder(new CompletedOrderRecord(foodRequestNode.request.orderId , orderList.findOrder(foodRequestNode.request.orderId).customerName , System.currentTimeMillis() ));
            queue.removeObject(foodRequestNode.request.orderId);
            orderList.removeOrder(foodRequestNode.request.orderId);
            finish();
        }
    }

    // button to delete order directly all lists
    public void deleteOrder(View view){
        Singleton singleton = Singleton.getInstance();


        if (source.equals("queue")){
            OrderList orderList = singleton.getSelectedList();
            FoodQueue foodQueue = singleton.getSelectedQueue();
            FoodRequestNode foodRequestNode = singleton.getSelectedFootRequestNode();
            RestaurantSystem system = singleton.getSelectedSystem();
            CompletedOrderStack deletedStack = singleton.getDeletedList();

            CompletedOrderRecord temp = new CompletedOrderRecord(foodRequestNode.request.orderId , orderList.findOrder(foodRequestNode.request.orderId).customerName , System.currentTimeMillis());

            deletedStack.push(temp);

            system.addCompletedOrder(temp);
            foodQueue.removeObject(foodRequestNode.request.orderId);
            orderList.removeOrder(foodRequestNode.request.orderId);

            finish();
        }

        if (source.equals("stack")){
            CompletedOrderNode completedOrderNode = singleton.getSelectedCompletedOrderNode();
            CompletedOrderStack completedOrderStack = singleton.getSelectedCompletedOrderStack();
            CompletedOrderStack deletedStack = singleton.getDeletedList();


            completedOrderStack.removeObject(completedOrderNode.record.orderId);
            deletedStack.removeObject(completedOrderNode.record.orderId);



            finish();
        }
        if (source.equals("active")){

            RestaurantSystem system = singleton.getSelectedSystem();
            OrderList list = singleton.getSelectedList();
            OrderNode order = singleton.getSelectedOrderNode();
            FoodQueue queue = singleton.getSelectedQueue();
            CompletedOrderStack deletedStack = singleton.getDeletedList();

            CompletedOrderRecord temp = new CompletedOrderRecord(order.order.orderId , order.order.customerName , System.currentTimeMillis());

            deletedStack.push(temp);

            system.addCompletedOrder(temp);
            queue.removeObject(order.order.orderId);
            list.removeOrder(order.order.orderId);

            finish();

            finish();

        }

    }


}







