package com.laman.myapp;

import static androidx.core.content.ContextCompat.startActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task; // Bu import mütləq olmalıdır
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class esasSehife extends AppCompatActivity {
    TextView gstrAd;
    DatabaseReference mDatabase;
    FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.esas_sehife);
        gstrAd = findViewById(R.id.GosterAd);
        mAuth = FirebaseAuth.getInstance();

        if (mAuth.getCurrentUser() != null) {
            String userId = mAuth.getCurrentUser().getUid();
            mDatabase = FirebaseDatabase.getInstance().getReference("Telebeler").child(userId);
            mDatabase.get().addOnCompleteListener(new OnCompleteListener<DataSnapshot>() {
                @Override
                public void onComplete(@NonNull Task<DataSnapshot> task) {
                    if (task.isSuccessful()) {
                        DataSnapshot snapshot = task.getResult();
                        if (snapshot.exists()) {
                            Telebe telebe = snapshot.getValue(Telebe.class);
                            if (telebe != null) {
                                gstrAd.setText("Xoş gəldin, " + telebe.ad + " " + telebe.soyad);
                            }
                        }
                    } else {
                        Toast.makeText(esasSehife.this, "Məlumat gətirilə bilmədi", Toast.LENGTH_SHORT).show();
                    }
                }
            });
        }
        TextView btnCixis = findViewById(R.id.btnCixis);
        btnCixis.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                FirebaseAuth.getInstance().signOut();
                Intent intent = new Intent(esasSehife.this, MainActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(intent);
                finish();
                Toast.makeText(esasSehife.this, "Sistemdən çıxış edildi", Toast.LENGTH_SHORT).show();
            }
        });
        LinearLayout btnhaqqinda= findViewById(R.id.btnHaqqinda);
        btnhaqqinda.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(esasSehife.this, HaqqindaActivity.class);
                startActivity(intent);
            }
        });
    }
}