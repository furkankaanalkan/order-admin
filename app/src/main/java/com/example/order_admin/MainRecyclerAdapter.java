package com.example.order_admin;


import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.recyclerview.widget.RecyclerView;

import com.example.order_admin.databinding.RecyclerRowBinding;

public class MainRecyclerAdapter extends RecyclerView.Adapter<MainRecyclerAdapter.MainRecyclerHolder> {



    public MainRecyclerAdapter () {

    }


    @Override
    public MainRecyclerAdapter.MainRecyclerHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        RecyclerRowBinding recyclerRowBinding = RecyclerRowBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        return new MainRecyclerAdapter.MainRecyclerHolder(recyclerRowBinding);
    }

    @Override
    public void onBindViewHolder(MainRecyclerAdapter.MainRecyclerHolder holder, int position) {

        //String name = typeStringName.get(position);
        //holder.binding.layoutRow.setText(name);

        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
            }
        });
    }

    @Override
    public int getItemCount() {
       return 0;
    }


    public class MainRecyclerHolder extends RecyclerView.ViewHolder {

        RecyclerRowBinding binding;

        public MainRecyclerHolder(RecyclerRowBinding binding) {
            super(binding.getRoot());
            this.binding = binding;

        }
    }


}
