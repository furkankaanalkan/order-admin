package com.example.order_admin;


import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.recyclerview.widget.RecyclerView;

import com.example.order_admin.databinding.RecyclerRowBinding;
import com.example.order_admin.linkedList.OrderList;
import com.example.order_admin.linkedList.OrderNode;

public class MainLinkedAdapter extends RecyclerView.Adapter<MainLinkedAdapter.MainRecyclerHolder> {


    OrderList orderList;

    public MainLinkedAdapter(OrderList orderList) {
        this.orderList = orderList;
    }


    @Override
    public MainLinkedAdapter.MainRecyclerHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        RecyclerRowBinding recyclerRowBinding = RecyclerRowBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        return new MainLinkedAdapter.MainRecyclerHolder(recyclerRowBinding);
    }

    @Override
    public void onBindViewHolder(MainLinkedAdapter.MainRecyclerHolder holder, int position) {

        int name = orderList.findPosition(position);
        holder.binding.layoutRow.setText(String.valueOf(name));

        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(holder.itemView.getContext() ,OrderDetailsActivity.class);

                OrderNode onClickLinked = orderList.onPositionObject(holder.getAdapterPosition());

                Singleton singleton = Singleton.getInstance();
                singleton.setSelectedOrderNode(onClickLinked);
                intent.putExtra("source", "active");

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
