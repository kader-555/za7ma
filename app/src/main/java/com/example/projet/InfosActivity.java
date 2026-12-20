package com.example.projet;

import android.os.Bundle;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class InfosActivity extends BaseActivity {
    private ImageButton facebookBtn, linkedinBtn, githubBtn, whatsappBtn;
    private TextView appInfoText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_infos);

        // Initialize views
        facebookBtn = findViewById(R.id.facebookButton);
        linkedinBtn = findViewById(R.id.linkedinButton);
        githubBtn = findViewById(R.id.githubButton);
        whatsappBtn = findViewById(R.id.whatsappButton);
        appInfoText = findViewById(R.id.appInfoText);

        // Set app information text
        appInfoText.setText(R.string.app_info_text);

        // Set click listeners for social media buttons
        facebookBtn.setOnClickListener(v -> openUrl("https://facebook.com/your_page"));
        linkedinBtn.setOnClickListener(v -> openUrl("https://linkedin.com/your_profile"));
        githubBtn.setOnClickListener(v -> openUrl("https://github.com/your_profile"));
        whatsappBtn.setOnClickListener(v -> openWhatsApp());
    }

    @Override
    protected int getLayoutResource() {
        return R.layout.activity_infos;
    }

    private void openUrl(String url) {
        Intent intent = new Intent(Intent.ACTION_VIEW);
        intent.setData(Uri.parse(url));
        startActivity(intent);
    }

    private void openWhatsApp() {
        try {
            String phoneNumber = "your_phone_number"; // Add your WhatsApp number here
            String url = "https://api.whatsapp.com/send?phone=" + phoneNumber;
            Intent intent = new Intent(Intent.ACTION_VIEW);
            intent.setData(Uri.parse(url));
            startActivity(intent);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}