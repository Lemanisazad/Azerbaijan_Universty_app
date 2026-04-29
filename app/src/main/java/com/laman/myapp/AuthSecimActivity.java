package com.laman.myapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.auth.FirebaseAuth;

public class AuthSecimActivity extends AppCompatActivity {
    Button btnGiris, btnQeydiyyat;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_auth_secim);

        btnGiris = findViewById(R.id.btnGirisSecim);
        btnQeydiyyat = findViewById(R.id.btnQeydiyyatSecim);
        btnGiris.setOnClickListener(v -> {
            Intent intent = new Intent(AuthSecimActivity.this, LoginActivity.class);
            startActivity(intent);
        });
        btnQeydiyyat.setOnClickListener(v -> {
            Intent intent = new Intent(AuthSecimActivity.this, MainActivity.class);
            startActivity(intent);
        });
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