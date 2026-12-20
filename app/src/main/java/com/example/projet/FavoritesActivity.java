package com.example.projet;


import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class FavoritesActivity extends BaseActivity {
    private RecyclerView recyclerView;
    private TextView emptyStateText;
    private FavoriteAdapter adapter;
    private FavoriteDatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("Favoris");

        dbHelper = new FavoriteDatabaseHelper(this);
        recyclerView = findViewById(R.id.recyclerFavorites);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        emptyStateText = findViewById(R.id.emptyStateText);

        List<String> favorites = dbHelper.getAllFavorites();
        adapter = new FavoriteAdapter(favorites,new FavoriteAdapter.OnItemClickListener() {
            @Override
            public void onViewClick(String name) {
                Intent intent = new Intent(FavoritesActivity.this, MainActivity.class);
                String formattedName = name.equalsIgnoreCase("Chaneb") ? "Chenab" : name;
                intent.putExtra("selected_place", formattedName);

                intent.addFlags(Intent.FLAG_ACTIVITY_REORDER_TO_FRONT);
                startActivity(intent);
              }
              @Override
            public void onDeleteClick(String name) {
                dbHelper.deleteFavorite(name);
                adapter.updateData(dbHelper.getAllFavorites());
                checkEmptyState();
                Toast.makeText(FavoritesActivity.this,name+ " supprimé avec succès", Toast.LENGTH_SHORT).show();
              }
        });
        recyclerView.setAdapter(adapter);
    }
    private void checkEmptyState(){
        if(adapter.getItemCount()==0){
            recyclerView.setVisibility(View.GONE);
            emptyStateText.setVisibility(View.VISIBLE);
        }else{
            recyclerView.setVisibility(View.VISIBLE);
            emptyStateText.setVisibility(View.GONE);
        }
    }
    @Override
    protected int getLayoutResource() {
        return R.layout.activity_favorites;
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        dbHelper.close();

    }
    @Override
    protected void onResume(){
        super.onResume();
        if (adapter!=null){
            adapter.updateData(dbHelper.getAllFavorites());
            checkEmptyState();
        }
    }
}