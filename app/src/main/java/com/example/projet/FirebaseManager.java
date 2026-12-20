package com.example.projet;

import android.util.Log;
import androidx.annotation.NonNull;
import com.google.firebase.database.*;

public class FirebaseManager {
    private static final String TAG = "FirebaseManager";
    private static FirebaseManager instance;
    private final DatabaseReference databaseReference;

    private FirebaseManager() {
        databaseReference = FirebaseDatabase.getInstance().getReference("places");
    }

    public static synchronized FirebaseManager getInstance() {
        if (instance == null) {
            instance = new FirebaseManager();
        }
        return instance;
    }

    public void listenToPlaceUpdates(String placeName, ValueEventListener listener) {
        databaseReference.child(placeName).child("wifi_count")
                .addValueEventListener(listener);
    }

    public void removePlaceListener(String placeName, ValueEventListener listener) {
        databaseReference.child(placeName).child("wifi_count")
                .removeEventListener(listener);
    }

    public void initializePlaceData() {
        // Initialize default data for places if they don't exist
        String[] places = {"dakar", "chenab", "switch"};
        for (String place : places) {
            databaseReference.child(place).child("wifi_count").get()
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful() && task.getResult().getValue() == null) {
                        databaseReference.child(place).child("wifi_count").setValue(0);
                    }
                });
        }
    }

    public void checkConnection(DatabaseReference.CompletionListener listener) {
        DatabaseReference connectedRef = FirebaseDatabase.getInstance().getReference(".info/connected");
        connectedRef.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                boolean connected = Boolean.TRUE.equals(snapshot.getValue(Boolean.class));
                Log.d(TAG, "Firebase connection state: " + (connected ? "connected" : "disconnected"));
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Log.w(TAG, "Firebase connection listener cancelled", error.toException());
            }
        });
    }
} 