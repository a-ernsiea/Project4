package com.example.proyek4;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.content.Intent;
import android.net.Uri;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        EditText urlEditText = findViewById(R.id.urlEditText);
        EditText locationEditText = findViewById(R.id.locationEditText);
        EditText phoneEditText = findViewById(R.id.phoneEditText);

        Button openWebsiteBtn = findViewById(R.id.openWebsiteBtn);
        Button openLocationBtn = findViewById(R.id.openLocationBtn);
        Button callBtn = findViewById(R.id.callBtn);

        // Tombol website
        openWebsiteBtn.setOnClickListener(v -> {
            String url = urlEditText.getText().toString().trim();
            if (!url.startsWith("http://") && !url.startsWith("https://")) {
                url = "https://" + url;
            }
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
            startActivity(intent);
        });

        // Tombol lokasi
        openLocationBtn.setOnClickListener(v -> {
            String location = locationEditText.getText().toString().trim();
            if (!location.isEmpty()) {
                Uri gmmIntentUri = Uri.parse("geo:0,0?q=" + Uri.encode(location));
                Intent mapIntent = new Intent(Intent.ACTION_VIEW, gmmIntentUri);
                mapIntent.setPackage("com.google.android.apps.maps");
                startActivity(mapIntent);
            }
        });

        // Tombol telepon
        callBtn.setOnClickListener(v -> {
            String phoneNumber = phoneEditText.getText().toString().trim();
            if (!phoneNumber.isEmpty()) {
                Uri uri = Uri.parse("tel:" + phoneNumber);
                Intent intent = new Intent(Intent.ACTION_DIAL, uri);
                startActivity(intent);
            }
        });
    }
}