package com.example.order_admin;

import android.content.Intent;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.recyclerview.widget.RecyclerView;

import com.example.order_admin.databinding.RecyclerRowBinding;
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

        Singleton singleton = Singleton.getInstance();
        CompletedOrderStack deletedStack = singleton.getDeletedList();

        if (stack.findObject(name) != null && deletedStack.findObject(name) != null) {
            holder.binding.statusText.setText("Silindi");
            holder.binding.statusBadge.setCardBackgroundColor(Color.parseColor("#FEE2E2"));
            holder.binding.statusText.setTextColor(Color.parseColor("#DC2626"));
        } else {
            holder.binding.statusText.setText("Bitti");
            holder.binding.statusBadge.setCardBackgroundColor(Color.parseColor("#D1FAE5"));
            holder.binding.statusText.setTextColor(Color.parseColor("#047857"));
        }

        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(holder.itemView.getContext() ,OrderDetailsActivity.class);

                CompletedOrderNode onClickLinked = stack.onPositionObject(holder.getAdapterPosition());

                Singleton singleton = Singleton.getInstance();
                singleton.setSelectedCompletedOrderNode(onClickLinked);
                intent.putExtra("source", "stack");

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
