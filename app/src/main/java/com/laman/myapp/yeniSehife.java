package com.laman.myapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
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

        Qeydiyyat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String Adi = Ad.getText().toString().trim();
                String Soyadi = Soyad.getText().toString().trim();
                String Milliyeti=Milliyet.getText().toString().trim();
                String DogumTarixi=DogumTarix.getText().toString().trim();
                String DogumYeri=DogumYer.getText().toString().trim();
                String IsNomi=IsNom.getText().toString().trim();
                String Bali=Bal.getText().toString().trim();
                String SexsiNomi=SexsiNom.getText().toString().trim();
                String QeydiyyatYeri=QeydiyyatYer.getText().toString().trim();
                String TamUnvani=TamUnvan.getText().toString().trim();
                String Mektebi=Mekteb.getText().toString().trim();
                String AtaAdi=AtaAd.getText().toString().trim();
                String AtaIsi=AtaIs.getText().toString().trim();
                String AtaNomi=AtaNom.getText().toString().trim();
                String AnaAdi=AnaAd.getText().toString().trim();
                String AnaIsi=AnaIs.getText().toString().trim();
                String AnaNomi=AnaNom.getText().toString().trim();
                String Kisii=kisi.getText().toString().trim();
                String Qadini=qadin.getText().toString().trim();
                if (Adi.isEmpty() || Soyadi.isEmpty() || (!kisi.isChecked() && !qadin.isChecked())) {
                    Toast.makeText(yeniSehife.this, "Bütün xanaları doldurun!", Toast.LENGTH_SHORT).show();
                } else {
                    firebaseYaddaSaxla();
                }
            }
        });
    }

    private void firebaseYaddaSaxla() {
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
                    Toast.makeText(yeniSehife.this, "Məlumatlar Firebase-ə yazıldı!", Toast.LENGTH_SHORT).show();
                    Intent intent = new Intent(yeniSehife.this, esasSehife.class);
                    startActivity(intent);
                    finish();
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(yeniSehife.this, "Xəta: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                });
    }
}