package com.example.coffeedatabase;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class CoffeeAdapter extends RecyclerView.Adapter<CoffeeAdapter.CoffeeViewHolder> {

    private List<Coffee> coffeeList;

    public CoffeeAdapter(List<Coffee> coffeeList) {
        this.coffeeList = coffeeList;
    }

    @NonNull
    @Override
    public CoffeeViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.coffee_item, parent, false);
        return new CoffeeViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull CoffeeViewHolder holder, int position) {
        Coffee coffee = coffeeList.get(position);
        holder.brandTextView.setText("ID: " + coffee.getId() + " - " + coffee.getBrand());
        holder.detailsTextView.setText("Packaging: " + coffee.getPackaging() + 
                ", Mass: " + coffee.getMass() + "g, Price: " + coffee.getPrice() + " rub");
    }

    @Override
    public int getItemCount() {
        return coffeeList.size();
    }

    public void updateCoffeeList(List<Coffee> newCoffeeList) {
        this.coffeeList = newCoffeeList;
        notifyDataSetChanged();
    }

    public static class CoffeeViewHolder extends RecyclerView.ViewHolder {
        public TextView brandTextView;
        public TextView detailsTextView;

        public CoffeeViewHolder(View view) {
            super(view);
            brandTextView = view.findViewById(R.id.brandTextView);
            detailsTextView = view.findViewById(R.id.detailsTextView);
        }
    }
}