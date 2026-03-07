package com.example.collegepredictor;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.animation.AlphaAnimation;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

public class profile extends AppCompatActivity {

    TextInputEditText etName, etEmail, et10th, et12th, etDiploma;
    MaterialButton btnSave;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        et10th = findViewById(R.id.et10th);
        et12th = findViewById(R.id.et12th);
        etDiploma = findViewById(R.id.etDiploma);
        btnSave = findViewById(R.id.btnSave);

        loadProfileData();

        btnSave.setOnClickListener(v -> {
            AlphaAnimation animation = new AlphaAnimation(1f, 0.85f);
            animation.setDuration(150);
            v.startAnimation(animation);

            if (validateInputs()) {
                saveProfileData();
            }
        });
    }

    private boolean validateInputs() {
        String name = etName.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String tenth = et10th.getText().toString().trim();
        String twelfth = et12th.getText().toString().trim();
        String diploma = etDiploma.getText().toString().trim();

        if (name.isEmpty() || email.isEmpty()) {
            Toast.makeText(this, "Name and Email are required", Toast.LENGTH_SHORT).show();
            return false;
        }

        if ((tenth.isEmpty() || twelfth.isEmpty()) && diploma.isEmpty()) {
            Toast.makeText(this, "Enter 10th & 12th OR Diploma percentage", Toast.LENGTH_SHORT).show();
            return false;
        }

        return true;
    }

    private void saveProfileData() {
        SharedPreferences prefs = getSharedPreferences("UserProfile", MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();

        editor.putString("name", etName.getText().toString().trim());
        editor.putString("email", etEmail.getText().toString().trim());
        editor.putString("tenth", et10th.getText().toString().trim());
        editor.putString("twelfth", et12th.getText().toString().trim());
        editor.putString("diploma", etDiploma.getText().toString().trim());

        editor.apply();

        Toast.makeText(this, "Profile saved successfully", Toast.LENGTH_SHORT).show();
    }

    private void loadProfileData() {
        SharedPreferences prefs = getSharedPreferences("UserProfile", MODE_PRIVATE);

        etName.setText(prefs.getString("name", ""));
        etEmail.setText(prefs.getString("email", ""));
        et10th.setText(prefs.getString("tenth", ""));
        et12th.setText(prefs.getString("twelfth", ""));
        etDiploma.setText(prefs.getString("diploma", ""));
    }
}