package com.laman.myapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.auth.FirebaseAuth;
import android.widget.Toast;

public class LoginActivity extends AppCompatActivity {
    TextInputEditText loginEmail, loginSifre;
    AppCompatButton btnDaxilOl;
    TextView textViewLoginLink;
    FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        mAuth = FirebaseAuth.getInstance();

        loginEmail = findViewById(R.id.editTextTextEmail);
        loginSifre = findViewById(R.id.editTextTextKod);
        btnDaxilOl = findViewById(R.id.button);
        textViewLoginLink = findViewById(R.id.textViewLoginLink);

        if (textViewLoginLink != null) {
            textViewLoginLink.setOnClickListener(v -> {
                Intent intent = new Intent(LoginActivity.this, MainActivity.class);
                startActivity(intent);
            });
        }

        btnDaxilOl.setOnClickListener(v -> {
            String email = loginEmail.getText().toString().trim();
            String sifre = loginSifre.getText().toString().trim();

            if (!email.isEmpty() && !sifre.isEmpty()) {
                mAuth.signInWithEmailAndPassword(email, sifre)
                        .addOnCompleteListener(task -> {
                            if (task.isSuccessful()) {
                                SharedPreferences prefs = getSharedPreferences("AppPrefs", MODE_PRIVATE);
                                prefs.edit().putBoolean("isLoggedIn", true).apply();

                                startActivity(new Intent(LoginActivity.this, PinKodActivity.class));
                                finish();
                            } else {
                                Toast.makeText(LoginActivity.this, "Xəta: " + task.getException().getMessage(), Toast.LENGTH_SHORT).show();
                            }
                        });
            } else {
                Toast.makeText(this, "Xanaları doldurun", Toast.LENGTH_SHORT).show();
            }
        });
    }
}