package com.example.myapplication4;

import android.content.Intent;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.auth.FirebaseAuth;

public class HomeActivity extends AppCompatActivity {

    LinearLayout profile, settings, alerts, analytics;
    TextView tvLogout;
    private FirebaseAnalytics mFirebaseAnalytics;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_home);

        // Initialize Firebase Analytics
        mFirebaseAnalytics = FirebaseAnalytics.getInstance(this);

        // Initialize dashboard items
        profile = findViewById(R.id.profile);
        settings = findViewById(R.id.settings);
        analytics = findViewById(R.id.analytics);
        alerts = findViewById(R.id.alerts);

        // Initialize logout button
        tvLogout = findViewById(R.id.tvLogout);

        // Dashboard click listeners
        profile.setOnClickListener(v ->
                startActivity(new Intent(HomeActivity.this, ProfileActivity.class))
        );

        settings.setOnClickListener(v ->
                startActivity(new Intent(HomeActivity.this, SettingsActivity.class))
        );

        alerts.setOnClickListener(v ->
                startActivity(new Intent(HomeActivity.this, AlertsActivity.class))
        );

        analytics.setOnClickListener(v ->
                startActivity(new Intent(HomeActivity.this, AnalyticsActivity.class))
        );

        // Logout click listener
        tvLogout.setOnClickListener(v -> {
            // 1. Sign out from FirebaseAuth
            FirebaseAuth.getInstance().signOut();
            Intent intent = new Intent(HomeActivity.this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        });
    }
}
