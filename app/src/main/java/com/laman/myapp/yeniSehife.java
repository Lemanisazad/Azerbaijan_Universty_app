package com.laman.myapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class yeniSehife extends AppCompatActivity {
    EditText Ad, Soyad, Milliyet, DogumTarix, DogumYer, IsNom, Bal, SexsiNom, QeydiyyatYer, TamUnvan, Mekteb, AtaAd, AtaIs, AtaNom, AnaAd, AnaIs, AnaNom;
    RadioButton kisi, qadin;
    Button Qeydiyyat;

    private FirebaseAuth mAuth;
    private DatabaseReference mDatabase;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.yeni_sehife);

        mAuth = FirebaseAuth.getInstance();
        mDatabase = FirebaseDatabase.getInstance().getReference("Telebeler");

        Ad = findViewById(R.id.etAd);
        Soyad = findViewById(R.id.etSoyad);
        Milliyet = findViewById(R.id.etMilliyyet);
        DogumTarix = findViewById(R.id.etDogumTarixi);
        DogumYer = findViewById(R.id.etDogulduguYer);
        IsNom = findViewById(R.id.etIsNomresi);
        Bal = findViewById(R.id.etBal);
        SexsiNom = findViewById(R.id.etMobil);
        QeydiyyatYer = findViewById(R.id.etQeydiyyatYeri);
        TamUnvan = findViewById(R.id.etUnvan);
        Mekteb = findViewById(R.id.etMezunYer);
        AtaAd = findViewById(R.id.etAtaAd);
        AtaIs = findViewById(R.id.etAtaIs);
        AtaNom = findViewById(R.id.etAtaTel);
        AnaAd = findViewById(R.id.etAnaAd);
        AnaIs = findViewById(R.id.etAnaIs);
        AnaNom = findViewById(R.id.etAnaTel);
        kisi = findViewById(R.id.rbKisi);
        qadin = findViewById(R.id.rbQadin);
        Qeydiyyat = findViewById(R.id.btnFinal);

        Qeydiyyat.setOnClickListener(v -> {
            String Adi = Ad.getText().toString().trim();
            String Soyadi = Soyad.getText().toString().trim();
            if (Adi.isEmpty() || Soyadi.isEmpty() || (!kisi.isChecked() && !qadin.isChecked())) {
                Toast.makeText(yeniSehife.this, "Bütün xanaları doldurun!", Toast.LENGTH_SHORT).show();
            } else {
                firebaseYaddaSaxla();
            }
        });
    }

    private void firebaseYaddaSaxla() {
        if (mAuth.getCurrentUser() == null) {
            Toast.makeText(this, "İstifadəçi tapılmadı!", Toast.LENGTH_SHORT).show();
            return;
        }

        String userId = mAuth.getCurrentUser().getUid();
        String cins = kisi.isChecked() ? "Kişi" : "Qadın";

        Telebe yeniTelebe = new Telebe();
        yeniTelebe.ad = Ad.getText().toString().trim();
        yeniTelebe.soyad = Soyad.getText().toString().trim();
        yeniTelebe.cins = cins;
        yeniTelebe.milliyyet = Milliyet.getText().toString().trim();
        yeniTelebe.dogumTarixi = DogumTarix.getText().toString().trim();
        yeniTelebe.dogumYeri = DogumYer.getText().toString().trim();
        yeniTelebe.isNomresi = IsNom.getText().toString().trim();
        yeniTelebe.bal = Bal.getText().toString().trim();
        yeniTelebe.tel = SexsiNom.getText().toString().trim();
        yeniTelebe.qeydiyyatYeri = QeydiyyatYer.getText().toString().trim();
        yeniTelebe.unvan = TamUnvan.getText().toString().trim();
        yeniTelebe.mezunYer = Mekteb.getText().toString().trim();
        yeniTelebe.ataAd = AtaAd.getText().toString().trim();
        yeniTelebe.ataIs = AtaIs.getText().toString().trim();
        yeniTelebe.ataTel = AtaNom.getText().toString().trim();
        yeniTelebe.anaAd = AnaAd.getText().toString().trim();
        yeniTelebe.anaIs = AnaIs.getText().toString().trim();
        yeniTelebe.anaTel = AnaNom.getText().toString().trim();

        mDatabase.child(userId).setValue(yeniTelebe)
                .addOnSuccessListener(aVoid -> {
                    SharedPreferences prefs = getSharedPreferences("AppPrefs", MODE_PRIVATE);
                    prefs.edit().putBoolean("isLoggedIn", true).apply();
                    Toast.makeText(yeniSehife.this, "Məlumatlar Firebase-ə yazıldı!", Toast.LENGTH_SHORT).show();
                    Intent intent = new Intent(yeniSehife.this, PinKodActivity.class);
                    intent.putExtra("FROM_REGISTRATION", true);
                    startActivity(intent);
                    finish();
                })
                .addOnFailureListener(e -> Toast.makeText(yeniSehife.this, "Xəta: " + e.getMessage(), Toast.LENGTH_SHORT).show());
    }
}