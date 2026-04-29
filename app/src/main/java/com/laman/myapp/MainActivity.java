package com.laman.myapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

public class MainActivity extends AppCompatActivity {
    EditText editTxtMil, editTxtKod, editTxtKodTkr;
    Button btnTamamla;
    FirebaseAuth mAuth;
    private boolean psswrdCrrct(String Password){
        if(Password.length() < 8) return false;
        boolean crctNum=false;
        boolean crctUpp=false;
        boolean crctSymbl=false;
        for(int i=0;i<Password.length();i++){
            char c=Password.charAt(i);
            int ascii=(int) c;
            if(ascii>=48 && ascii<=57) crctNum=true;

            else if(ascii>=65 && ascii<=90) crctUpp=true;

            else if(ascii>=33 && ascii<=47) crctSymbl=true;
            else if(ascii>=58 && ascii<=64) crctSymbl=true;
            else if(ascii>=91 && ascii<=96) crctSymbl=true;
            else if(ascii>=123 && ascii<=126) crctSymbl=true;
        }
        return crctNum && crctUpp && crctSymbl;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        mAuth = FirebaseAuth.getInstance();

        btnTamamla = findViewById(R.id.button);
        editTxtKod = findViewById(R.id.editTextTextKod);
        editTxtKodTkr = findViewById(R.id.editTextTextKodTekrar);
        editTxtMil = findViewById(R.id.editTextTextEmail);

        btnTamamla.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String mail = editTxtMil.getText().toString().trim();
                String kod = editTxtKod.getText().toString().trim();
                String kodTkr = editTxtKodTkr.getText().toString().trim();

                if (mail.isEmpty() || kod.isEmpty() || kodTkr.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Bütün xanaları doldurun!", Toast.LENGTH_SHORT).show();
                }
                else if (!psswrdCrrct(kod)) {
                    Toast.makeText(MainActivity.this, "Şifrə təhlükəsizlik qaydalarına uyğun deyil! (8+ simvol, Böyük hərf, Rəqəm, Simvol)", Toast.LENGTH_LONG).show();
                }
                else if (!kod.equals(kodTkr)) {
                    Toast.makeText(MainActivity.this, "Şifrələr eyni deyil!", Toast.LENGTH_SHORT).show();
                }
                else {

                    btnTamamla.setEnabled(false);

                    mAuth.createUserWithEmailAndPassword(mail, kod)
                            .addOnCompleteListener(MainActivity.this, task -> {
                                btnTamamla.setEnabled(true);

                                if (task.isSuccessful()) {
                                    Toast.makeText(MainActivity.this, "Qeydiyyat uğurlu!", Toast.LENGTH_SHORT).show();
                                    Intent intent = new Intent(MainActivity.this, yeniSehife.class);
                                    intent.putExtra("user_email", mail);
                                    startActivity(intent);
                                    finish();
                                } else {
                                    String errorMsg = task.getException() != null ? task.getException().getMessage() : "Naməlum xəta";
                                    Toast.makeText(MainActivity.this, "Xəta: " + errorMsg, Toast.LENGTH_LONG).show();
                                }
                            });
                }
            }
        });
    }
}