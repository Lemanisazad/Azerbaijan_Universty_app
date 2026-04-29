package com.laman.myapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.auth.FirebaseAuth;

public class LoginActivity extends AppCompatActivity {
    EditText loginEmail, loginSifre;
    Button btnDaxilOl;
    FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        mAuth = FirebaseAuth.getInstance();
        loginEmail = findViewById(R.id.loginEmail);
        loginSifre = findViewById(R.id.loginSifre);
        btnDaxilOl = findViewById(R.id.btnDaxilOl);

        btnDaxilOl.setOnClickListener(v -> {
            String email = loginEmail.getText().toString().trim();
            String sifre = loginSifre.getText().toString().trim();

            if (!email.isEmpty() && !sifre.isEmpty()) {
                mAuth.signInWithEmailAndPassword(email, sifre)
                        .addOnCompleteListener(task -> {
                            if (task.isSuccessful()) {
                                startActivity(new Intent(LoginActivity.this, esasSehife.class));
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
