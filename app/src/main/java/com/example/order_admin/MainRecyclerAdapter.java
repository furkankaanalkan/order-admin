package com.example.order_admin;


import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.recyclerview.widget.RecyclerView;

import com.example.order_admin.databinding.RecyclerRowBinding;
import com.example.order_admin.linkedList.OrderList;
import com.example.order_admin.linkedList.OrderNode;

public class MainRecyclerAdapter extends RecyclerView.Adapter<MainRecyclerAdapter.MainRecyclerHolder> {

    OrderList orderList;

    public MainRecyclerAdapter (OrderList orderList) {
        this.orderList = orderList;
    }


    @Override
    public MainRecyclerAdapter.MainRecyclerHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        RecyclerRowBinding recyclerRowBinding = RecyclerRowBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        return new MainRecyclerAdapter.MainRecyclerHolder(recyclerRowBinding);
    }

    @Override
    public void onBindViewHolder(MainRecyclerAdapter.MainRecyclerHolder holder, int position) {

        int name = orderList.findPosition(position);
        holder.binding.layoutRow.setText(String.valueOf(name));

        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(holder.itemView.getContext() ,OrderDetailsActivity.class);

                OrderNode onClickLinkedList = orderList.onPositionObject(holder.getAdapterPosition());

                Singleton singleton = Singleton.getInstance();
                singleton.setSelectedOrderList(onClickLinkedList);


                holder.itemView.getContext().startActivity(intent);
            }
        });
    }

    @Override
    public int getItemCount() {
       return orderList.findSize();
    }


    public class MainRecyclerHolder extends RecyclerView.ViewHolder {

        RecyclerRowBinding binding;

        public MainRecyclerHolder(RecyclerRowBinding binding) {
            super(binding.getRoot());
            this.binding = binding;

        }
    }


}
