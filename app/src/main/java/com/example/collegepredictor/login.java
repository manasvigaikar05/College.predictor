package com.example.collegepredictor;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;

public class login extends AppCompatActivity {

    EditText loginEmail, loginPassword;
    Button loginButton;
    TextView goToRegister;
    FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        // CONNECT XML IDs
        loginEmail = findViewById(R.id.loginEmail);
        loginPassword = findViewById(R.id.loginPassword);
        loginButton = findViewById(R.id.loginButton);
        goToRegister = findViewById(R.id.goToRegister);

        mAuth = FirebaseAuth.getInstance();

        loginButton.setOnClickListener(v -> {

            String email = loginEmail.getText().toString();
            String password = loginPassword.getText().toString();

            if(TextUtils.isEmpty(email)){
                loginEmail.setError("Enter Email");
                return;
            }

            if(TextUtils.isEmpty(password)){
                loginPassword.setError("Enter Password");
                return;
            }

            mAuth.signInWithEmailAndPassword(email, password)
                    .addOnCompleteListener(this, task -> {
                        if (task.isSuccessful()) {
                            Toast.makeText(login.this,"Login Successful",Toast.LENGTH_SHORT).show();
                            Intent intent = new Intent(login.this, dashboard.class);
                            startActivity(intent);
                            finish();
                        } else {
                            Toast.makeText(login.this, "Login Failed: " + task.getException().getMessage(),
                                    Toast.LENGTH_SHORT).show();
                        }
                    });
        });

        goToRegister.setOnClickListener(v -> {

            Intent intent = new Intent(login.this, Registration.class);
            startActivity(intent);

        });
    }
}