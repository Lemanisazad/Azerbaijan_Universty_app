package com.laman.myapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView; // Button əvəzinə TextView import edildi
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.auth.FirebaseAuth;

public class AuthSecimActivity extends AppCompatActivity {
    TextView btnGiris, btnQeydiyyat;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_auth_secim);

        btnGiris = findViewById(R.id.btnGirisSecim);
        btnQeydiyyat = findViewById(R.id.btnQeydiyyatSecim);

        if (btnGiris != null) {
            btnGiris.setOnClickListener(v -> {
                Intent intent = new Intent(AuthSecimActivity.this, LoginActivity.class);
                startActivity(intent);
            });
        }

        if (btnQeydiyyat != null) {
            btnQeydiyyat.setOnClickListener(v -> {
                Intent intent = new Intent(AuthSecimActivity.this, MainActivity.class);
                startActivity(intent);
            });
        }
    }

    @Override
    protected void onStart() {
        super.onStart();
        if (FirebaseAuth.getInstance().getCurrentUser() != null) {
            startActivity(new Intent(this, esasSehife.class));
            finish();
        }
    }
}