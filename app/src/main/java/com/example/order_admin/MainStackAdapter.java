package com.example.order_admin;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.recyclerview.widget.RecyclerView;

import com.example.order_admin.databinding.RecyclerRowBinding;
import com.example.order_admin.queue.FoodRequestNode;
import com.example.order_admin.stack.CompletedOrderNode;
import com.example.order_admin.stack.CompletedOrderStack;

public class MainStackAdapter extends RecyclerView.Adapter<MainStackAdapter.MainStackHolder> {

    CompletedOrderStack stack;

    public MainStackAdapter(CompletedOrderStack stack){
        this.stack = stack;
    }
    @Override
    public MainStackAdapter.MainStackHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        RecyclerRowBinding recyclerRowBinding = RecyclerRowBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        return new MainStackAdapter.MainStackHolder(recyclerRowBinding);
    }

    @Override
    public void onBindViewHolder(MainStackAdapter.MainStackHolder holder, int position) {
        int name = stack.findPosition(position);
        holder.binding.layoutRow.setText(String.valueOf(name));

        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(holder.itemView.getContext() ,OrderDetailsActivity.class);

                CompletedOrderNode onClickLinked = stack.onPositionObject(holder.getAdapterPosition());

                Singleton singleton = Singleton.getInstance();
                singleton.setSelectedCompletedOrderNode(onClickLinked);


                holder.itemView.getContext().startActivity(intent);
            }
        });

    }

    @Override
    public int getItemCount() {
        return stack.findsize();
    }
    public class MainStackHolder extends RecyclerView.ViewHolder {

        RecyclerRowBinding binding;

        public MainStackHolder(RecyclerRowBinding binding) {
            super(binding.getRoot());
            this.binding = binding;

        }
    }

}
