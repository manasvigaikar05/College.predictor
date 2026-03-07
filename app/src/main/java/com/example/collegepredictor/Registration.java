package com.example.collegepredictor;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class Registration extends AppCompatActivity {

    EditText emailField, passwordField, confirmPasswordField;
    Button registerButton;
    TextView loginText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registration);

        emailField = findViewById(R.id.email);
        passwordField = findViewById(R.id.password);
        confirmPasswordField = findViewById(R.id.confirmPassword);
        registerButton = findViewById(R.id.registerButton);
        loginText = findViewById(R.id.loginText);

        registerButton.setOnClickListener(v -> registerUser());

        loginText.setOnClickListener(v -> {
            Intent intent = new Intent(Registration.this, login.class);
            startActivity(intent);
            finish();
        });
    }

    private void registerUser() {

        String email = emailField.getText().toString().trim();
        String password = passwordField.getText().toString().trim();
        String confirmPassword = confirmPasswordField.getText().toString().trim();

        if (TextUtils.isEmpty(email)) {
            emailField.setError("Enter email");
            return;
        }

        if (TextUtils.isEmpty(password)) {
            passwordField.setError("Enter password");
            return;
        }

        if (TextUtils.isEmpty(confirmPassword)) {
            confirmPasswordField.setError("Confirm password");
            return;
        }

        if (!password.equals(confirmPassword)) {
            confirmPasswordField.setError("Password not matching");
            return;
        }

        Toast.makeText(this, "Registration Successful", Toast.LENGTH_SHORT).show();

        Intent intent = new Intent(Registration.this, login.class);
        startActivity(intent);
        finish();
    }
}