package com.example.collegepredictor;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main); // splash layout

        new Handler(Looper.getMainLooper()).postDelayed(() -> {

            // Splash → Registration
            Intent intent = new Intent(
                    MainActivity.this,
                    Registration.class
            );
            startActivity(intent);
            finish(); // prevent back to splash

        }, 3000); // 3 seconds
    }
}