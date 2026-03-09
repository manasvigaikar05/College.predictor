package com.example.collegepredictor;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main); // splash layout

        new Handler(Looper.getMainLooper()).postDelayed(() -> {

            FirebaseUser currentUser = FirebaseAuth.getInstance().getCurrentUser();
            if (currentUser != null) {
                // User is already logged in -> Dashboard
                Intent intent = new Intent(MainActivity.this, dashboard.class);
                startActivity(intent);
            } else {
                // User is not logged in -> Registration
                Intent intent = new Intent(MainActivity.this, Registration.class);
                startActivity(intent);
            }
            finish();

        }, 3000); // 3 seconds
    }
}