package com.example.order_admin;

import android.content.Intent;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.recyclerview.widget.RecyclerView;

import com.example.order_admin.databinding.RecyclerRowBinding;
import com.example.order_admin.queue.FoodQueue;
import com.example.order_admin.queue.FoodRequestNode;

public class MainQueueAdapter extends RecyclerView.Adapter<MainQueueAdapter.MainQueueHolder> {

    FoodQueue queue;


    public MainQueueAdapter (FoodQueue queue){
        this.queue = queue;
    }

    @Override
    public MainQueueAdapter.MainQueueHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        RecyclerRowBinding recyclerRowBinding = RecyclerRowBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        return new MainQueueAdapter.MainQueueHolder(recyclerRowBinding);
    }

    @Override
    public void onBindViewHolder(MainQueueAdapter.MainQueueHolder holder, int position) {
        int name = queue.findPosition(position);
        holder.binding.layoutRow.setText(String.valueOf(name));

        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(holder.itemView.getContext() ,OrderDetailsActivity.class);

                FoodRequestNode onClickLinked = queue.onPositionObject(holder.getAdapterPosition());

                Singleton singleton = Singleton.getInstance();
                singleton.setSelectedFootRequestNode(onClickLinked);
                intent.putExtra("source", "queue");

                holder.itemView.getContext().startActivity(intent);
            }
        });

    }

    @Override
    public int getItemCount() {
        return queue.size();
    }

    public class MainQueueHolder extends RecyclerView.ViewHolder {

        RecyclerRowBinding binding;

        public MainQueueHolder(RecyclerRowBinding binding) {
            super(binding.getRoot());
            this.binding = binding;

            this.binding.statusText.setText("mutfakta");
            this.binding.statusText.setTextColor(Color.parseColor("#B45309"));

        }
    }

}
