package com.example.projet;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import com.google.android.material.navigation.NavigationView;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.Calendar;

public class MainActivity extends BaseActivity {

    ImageButton  localisation1, favorite1, share1, type1, share2, type2, localisation2, favorite2,favorite3,share3,type3,localisation3;
    TextView title1, title2,title3, status1, status2, nbPersons1, nbPersons2,nbPersons3,status3;
    View greenCircle1, redCircle1, greenCircle2, redCircle2,greenCircle3,redCircle3;;

    private FavoriteDatabaseHelper dbHelper;
    private FirebaseManager firebaseManager;
    private ValueEventListener dakarListener;
    private ValueEventListener chenabListener;
    private ValueEventListener switchListener;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        dbHelper = new FavoriteDatabaseHelper(this);
        
        // Initialize Firebase Manager
        firebaseManager = FirebaseManager.getInstance();
        firebaseManager.initializePlaceData();
        
        handleHighlight();
        // Initialize all UI components

        initializeViews();
        setupClickListeners();
        statusVerify();
        updateFavoriteButtons();
        setupFirebaseListeners();
    }
    @Override
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        handleHighlight();
    }

    @Override
    protected int getLayoutResource() {
        return R.layout.activity_main;
    }

    private void initializeViews() {
        // Dakar views
        favorite1 = findViewById(R.id.favorite_dakar);
        status1 = findViewById(R.id.status_dakar);
        localisation1 = findViewById(R.id.localisation_dakar);
        share1 = findViewById(R.id.share_dakar);
        nbPersons1 = findViewById(R.id.nbPersons_dakar);
        type1 = findViewById(R.id.type_dakar);
        greenCircle1 = findViewById(R.id.greenCircle);
        redCircle1 = findViewById(R.id.redCircle);

        // Chenab views
        favorite2 = findViewById(R.id.favorite_chenab);
        status2 = findViewById(R.id.status_chenab);
        localisation2 = findViewById(R.id.localisation_chenab);
        share2 = findViewById(R.id.share_chenab);
        nbPersons2 = findViewById(R.id.nb_of_persons_chenab);
        type2 = findViewById(R.id.type_chenab);
        greenCircle2 = findViewById(R.id.greenCircle_chenab);
        redCircle2 = findViewById(R.id.redCircle_chenab);

        //Switch views
        favorite3 = findViewById(R.id.favorite_switch);
        status3 = findViewById(R.id.status_switch);
        localisation3 = findViewById(R.id.localisation_switch);
        share3 = findViewById(R.id.share_switch);
        nbPersons3 = findViewById(R.id.nb_of_persons_switch);
        type3 = findViewById(R.id.type_switch);
        greenCircle3 = findViewById(R.id.greenCircle_switch);
        redCircle3 = findViewById(R.id.redCircle_switch);
    }


    public void updateFavoriteButton(ImageButton button, String name) {
        boolean isFavorite = dbHelper.isFavorite(name);
        button.setImageResource(
                isFavorite ? R.drawable.ic_star_filled : R.drawable.ic_star_empty
        );

    }
    public void toggleFavorite(String name, ImageButton button) {
        if (dbHelper.isFavorite(name)){
            dbHelper.deleteFavorite(name);
            showToast(name+"  Supprimé des favoris");
        }else{
            dbHelper.addFavorite(name);
            showToast(name+"  Ajouté aux favoris");
        }
        updateFavoriteButton(button,name);
    }

    private void setupClickListeners() {
        //Buttons favoris
        favorite1.setOnClickListener(v -> toggleFavorite("Dakar", favorite1));
        favorite2.setOnClickListener(v -> toggleFavorite("Chenab", favorite2));
        favorite3.setOnClickListener(v -> toggleFavorite("Switch", favorite3));

        // Dakar click listeners
        localisation1.setOnClickListener(v -> openMaps("VJ42+HGW, Sousse"));
        share1.setOnClickListener(v -> shareDakarInfo());

        // Chenab click listeners
        localisation2.setOnClickListener(v -> openMaps("12 Rte de la Plage, Hammam Sousse"));
        share2.setOnClickListener(v -> shareChenabInfo());

        //Switch click listeners
        // Listeners Switch
        localisation3.setOnClickListener(v -> openMaps("VH5W+5W5, Hammam Sousse"));
        share3.setOnClickListener(v -> shareSwitchInfo());
    }
    private void updateFavoriteButtons() {
        updateFavoriteButton(favorite1, "Dakar");
        updateFavoriteButton(favorite2, "Chenab");
        updateFavoriteButton(favorite3, "Switch");
    }

    private void openMaps(String location) {
        // Créer l'URI Google Maps avec la localisation dynamique
        String uri = "geo:0,0?q=" + Uri.encode(location);

        Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(uri));

        // Essayer d'ouvrir dans l'application Google Maps
        intent.setPackage("com.google.android.apps.maps");

        // Vérifier si Maps est installé
        if (intent.resolveActivity(getPackageManager()) != null) {
            startActivity(intent);
        }
        else {
            // Fallback : ouvrir dans un navigateur
            try {
                Intent browserIntent = new Intent(Intent.ACTION_VIEW,
                        Uri.parse("https://www.google.com/maps/search/?api=1&query=" + Uri.encode(location)));
                startActivity(browserIntent);
            } catch (Exception e) {
                showToast("Aucune application de cartes installée !");
            }
        }
    }

    private void shareDakarInfo() {
        String uri = "https://maps.app.goo.gl/RDHAYNDk1V8ngsSs6?g_st=com.google.maps.preview.copy";
        String message = "☕ Café: Dakar\n" +
                "🔐 Status: " + status1.getText() + "\n" +
                "\uD83D\uDCCD Localisation:"+uri+", Sousse\n" +
                "👥 Nombre de personnes: " + nbPersons1.getText();
        shareContent(message);
    }

    private void shareChenabInfo() {
        String message = "\uD83C\uDF7D Resto: Chenab\n" +
                "🔐 Status: " + status2.getText() + "\n" +
                "\uD83D\uDCCD Localisation: 12 Rte de la Plage, Hammam Sousse\n" +
                "👥 Nombre de personnes: " + nbPersons2.getText();
        shareContent(message);
    }
    private void shareSwitchInfo() {
        String message = "☕ Café: Switch\n" +
                "🔐 Status: " + status3.getText() + "\n" +
                "\uD83D\uDCCD Localisation: VH5W+5W5, Hammam Sousse\n" +
                "👥 Nombre de personnes: " + nbPersons3.getText();
        shareContent(message);
    }

    private void shareContent(String message) {
        Intent intent = new Intent(Intent.ACTION_SEND);
        intent.setType("text/plain");
        intent.putExtra(Intent.EXTRA_TEXT, message);
        startActivity(Intent.createChooser(intent, "Partager via"));
    }

    private void statusVerify() {
        try {
            Calendar calendar = Calendar.getInstance();
            int hour = calendar.get(Calendar.HOUR_OF_DAY);

            // Update Dakar status
            updateStatus(
                    hour >= 8 && hour < 24,
                    status1,
                    greenCircle1,
                    redCircle1,
                    "ouverte",
                    "fermée"
            );

            // Update Chenab status (24/7 open)
            updateStatus(
                    true,
                    status2,
                    greenCircle2,
                    redCircle2,
                    "ouverte 24/24",
                    "fermée"
            );
            updateStatus(
                    hour >= 7 && hour < 24,
                    status3,
                    greenCircle3,
                    redCircle3,
                    "ouverte",
                    "fermée"
            );

        } catch (Exception e) {
            showToast("Erreur: " + e.getMessage());
            Log.e("StatusVerify", "Error: " + e.getMessage());
        }
    }

    private void updateStatus(boolean isOpen,
                              TextView statusView,
                              View greenCircle,
                              View redCircle,
                              String openText,
                              String closedText) {
        if (statusView == null) return;

        if (isOpen) {
            statusView.setText(openText);
            statusView.setTextColor(ContextCompat.getColor(this, R.color.green));
            greenCircle.setVisibility(View.VISIBLE);
            redCircle.setVisibility(View.GONE);
        } else {
            statusView.setText(closedText);
            statusView.setTextColor(ContextCompat.getColor(this, R.color.red));
            greenCircle.setVisibility(View.GONE);
            redCircle.setVisibility(View.VISIBLE);
        }
    }
    private void handleHighlight() {
        Intent intent = getIntent();
        if (intent != null && intent.hasExtra("selected_place")) {
            String placeName = intent.getStringExtra("selected_place").toLowerCase();
            String layoutId;

            // Gestion des noms spéciaux
            switch(placeName) {
                case "chenab":
                    layoutId = "relayout_chenab";
                    break;
                case "switch":
                    layoutId = "relayout_switch";
                    break;
                default:
                    layoutId = "relayout_" + placeName;
            }

            int resId = getResources().getIdentifier(layoutId, "id", getPackageName());

            if (resId != 0) {
                View placeLayout = findViewById(resId);
                if (placeLayout != null) {
                    Drawable originalBackground = placeLayout.getBackground();
                    placeLayout.setBackgroundColor(ContextCompat.getColor(this, R.color.highlight_yellow));

                    new Handler(Looper.getMainLooper()).postDelayed(() -> {
                        placeLayout.setBackground(originalBackground);
                    }, 2000);
                }
            } else {
                Log.e("Highlight", "Layout introuvable pour: " + layoutId);
            }
        }
    }

    private void setupFirebaseListeners() {
        // Listen for Dakar's WiFi count updates
        DatabaseReference databaseReference = FirebaseDatabase.getInstance().getReference();
        databaseReference.child("dakar").addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {
                if (dataSnapshot.exists()) {
                    int peopleCount = dataSnapshot.getValue(Integer.class);
                    nbPersons1.setText(String.valueOf(peopleCount) + " personnes");
                }
            }

            @Override
            public void onCancelled(DatabaseError error) {
                Log.e("Firebase", "Error reading Dakar count: " + error.getMessage());
                showToast("Erreur de connexion pour Dakar");
            }
        });

        // Listen for Chenab's WiFi count updates
        databaseReference.child("chenab").addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {
                if (dataSnapshot.exists()) {
                    int peopleCount = dataSnapshot.getValue(Integer.class);
                    nbPersons2.setText(String.valueOf(peopleCount) + " personnes");
                }
            }

            @Override
            public void onCancelled(DatabaseError error) {
                Log.e("Firebase", "Error reading Chenab count: " + error.getMessage());
                showToast("Erreur de connexion pour Chenab");
            }
        });

        // Listen for Switch's WiFi count updates
        databaseReference.child("switch").addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {
                if (dataSnapshot.exists()) {
                    int peopleCount = dataSnapshot.getValue(Integer.class);
                    nbPersons3.setText(String.valueOf(peopleCount) + " personnes");
                }
            }

            @Override
            public void onCancelled(DatabaseError error) {
                Log.e("Firebase", "Error reading Switch count: " + error.getMessage());
                showToast("Erreur de connexion pour Switch");
            }
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        // Remove Firebase listeners
        if (firebaseManager != null) {
            if (dakarListener != null) {
                firebaseManager.removePlaceListener("dakar", dakarListener);
            }
            if (chenabListener != null) {
                firebaseManager.removePlaceListener("chenab", chenabListener);
            }
            if (switchListener != null) {
                firebaseManager.removePlaceListener("switch", switchListener);
            }
        }
        if (dbHelper != null) {
            dbHelper.close();
        }
    }

    private void showToast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }

}