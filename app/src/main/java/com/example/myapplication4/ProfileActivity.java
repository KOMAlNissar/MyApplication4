package com.example.myapplication4;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class ProfileActivity extends AppCompatActivity {

    TextView tvName, tvEmail, tvPhone, tvWebsite, tvFollowers, tvPhotos, tvFollowing;
    FirebaseDatabase database;
    DatabaseReference reference;
    Button edit;   // ← keep only this one

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_profile);

        // Firebase reference
        database = FirebaseDatabase.getInstance();
        reference = database.getReference("Profile2");

        // Initialize TextViews
        tvName      = findViewById(R.id.tv_name);
        tvEmail     = findViewById(R.id.email);
        tvPhone     = findViewById(R.id.phone);
        tvWebsite   = findViewById(R.id.website);
        tvFollowers = findViewById(R.id.followers);
        tvPhotos    = findViewById(R.id.photos);
        tvFollowing = findViewById(R.id.following);

        // Fix: assign to the field variable
        edit = findViewById(R.id.btn_edit_profile);

        edit.setOnClickListener(v -> {
            Intent i = new Intent(ProfileActivity.this, EditProfileActivity.class);
            startActivity(i);
        });

        // Read data from Firebase
        reference.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {

                if (snapshot.exists()) {
                    tvName.setText(snapshot.child("name").getValue(String.class));
                    tvEmail.setText(snapshot.child("email").getValue(String.class));
                    tvPhone.setText(snapshot.child("phone").getValue(String.class));
                    tvWebsite.setText(snapshot.child("website").getValue(String.class));

                    tvFollowers.setText(String.valueOf(snapshot.child("followers").getValue(Long.class)));
                    tvPhotos.setText(String.valueOf(snapshot.child("photos").getValue(Long.class)));
                    tvFollowing.setText(String.valueOf(snapshot.child("following").getValue(Long.class)));
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(ProfileActivity.this, "Failed: " + error.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}
