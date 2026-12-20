package com.example.projet;


import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;
public class FavoriteAdapter extends RecyclerView.Adapter<FavoriteAdapter.FavoriteViewHolder> {

    public interface OnItemClickListener {
        void onViewClick(String name);
        void onDeleteClick(String name);
    }
    private List<String> favoriteList;
    private OnItemClickListener listener;

    public FavoriteAdapter(List<String> favoriteList, OnItemClickListener listener) {
        this.favoriteList = favoriteList;
        this.listener = listener;
    }
    public void updateData(List<String> newList) {
        this.favoriteList = newList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public FavoriteAdapter.FavoriteViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
      View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_favorite, parent, false);
        return new FavoriteViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull FavoriteAdapter.FavoriteViewHolder holder, int position) {
    String name = favoriteList.get(position);
    holder.placeName.setText(name);
    holder.viewButton.setOnClickListener(v -> listener.onViewClick(name));
    holder.deleteButton.setOnClickListener(v -> listener.onDeleteClick(name));
    }

    @Override
    public int getItemCount() {
        return favoriteList.size();
    }
    static class FavoriteViewHolder extends RecyclerView.ViewHolder {
        TextView placeName;
        ImageButton viewButton;
        ImageButton deleteButton;
        public FavoriteViewHolder(@NonNull View itemView) {
            super(itemView);
            placeName = itemView.findViewById(R.id.placeName);
            viewButton = itemView.findViewById(R.id.viewButton);
            deleteButton = itemView.findViewById(R.id.deleteButton);
        }
    }
}
