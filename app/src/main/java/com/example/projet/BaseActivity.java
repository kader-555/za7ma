package com.example.projet;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.annotation.ColorInt;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import com.google.android.material.navigation.NavigationView;

public abstract class BaseActivity extends AppCompatActivity {
    DrawerLayout drawerLayout;
    protected NavigationView navigationView;
    protected ImageButton menuButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(getLayoutResource());

        // Initialisation commune
        drawerLayout = findViewById(R.id.drawer_layout);
        navigationView = findViewById(R.id.navigation_view);
        menuButton = findViewById(R.id.menuButton);
        setupNavigation();
    }

    protected abstract int getLayoutResource();

    private void setupNavigation() {
        menuButton.setOnClickListener(v -> drawerLayout.openDrawer(GravityCompat.START));

        navigationView.setNavigationItemSelectedListener(item -> {
            handleNavigationItemSelected(item);
            drawerLayout.closeDrawer(GravityCompat.START);
            return true;
        });
    }

    protected void handleNavigationItemSelected(MenuItem item) {
        int itemId = item.getItemId();
        if (itemId == R.id.homeItem) {
            if(!(this instanceof MainActivity)){
            startActivity(new Intent(this, MainActivity.class));}
        } else if (itemId == R.id.favorite) {
            if(!(this instanceof FavoritesActivity)){
            startActivity(new Intent(this, FavoritesActivity.class));}
        } else if (itemId == R.id.infos) {
            if(!(this instanceof InfosActivity)){
                startActivity(new Intent(this, InfosActivity.class));}
        }
    }




}