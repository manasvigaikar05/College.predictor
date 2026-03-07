package com.example.collegepredictor;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;

public class dashboard extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        // Predict Button
        MaterialButton btnPredict = findViewById(R.id.btnPredict);
        if (btnPredict != null) {
            btnPredict.setOnClickListener(v ->
                    startActivity(new Intent(dashboard.this, Prediction.class))
            );
        }

        // Tips Card
        View cardTips = findViewById(R.id.tipTitle);
        if (cardTips != null) {
            cardTips.setOnClickListener(v ->
                    startActivity(new Intent(dashboard.this, tips.class))
            );
        }

        // Alerts Card
        View cardAlerts = findViewById(R.id.cardAlerts);
        if (cardAlerts != null) {
            cardAlerts.setOnClickListener(v ->
                    startActivity(new Intent(dashboard.this, Alerts.class))
            );
        }

        // colleges Card
        View cardColleges = findViewById(R.id.cardColleges);
        if (cardColleges != null) {
            cardColleges.setOnClickListener(v ->
                    startActivity(new Intent(dashboard.this, colleges.class))
            );
        }

        // Profile Card
        View profileCard = findViewById(R.id.Profile);
        if (profileCard != null) {
            profileCard.setOnClickListener(v ->
                    startActivity(new Intent(dashboard.this, profile.class))
            );
        }
    }
}