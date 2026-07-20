package com.laman.myapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class PinKodActivity extends AppCompatActivity {

    private String daxilEdilenKod = "";
    private String birinciDaxilEdilenPin = "";
    private boolean isSettingUpPin = false;

    private TextView txtPinTitle;
    private TextView txtSifreniUnutdum;
    private View dot1, dot2, dot3, dot4;
    private SharedPreferences prefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pin_kod);

        prefs = getSharedPreferences("AppPrefs", MODE_PRIVATE);
        String savedPin = prefs.getString("userPin", null);

        boolean qeydiyyatdanGelen = getIntent().getBooleanExtra("FROM_REGISTRATION", false);

        if (!qeydiyyatdanGelen) {
            boolean isLoggedIn = prefs.getBoolean("isLoggedIn", false);
            if (!isLoggedIn) {
                Intent intent = new Intent(PinKodActivity.this, AuthSecimActivity.class);
                startActivity(intent);
                finish();
                return;
            }
        }

        txtPinTitle = findViewById(R.id.txtPinTitle);
        txtSifreniUnutdum = findViewById(R.id.txtSifreniUnutmusan);
        dot1 = findViewById(R.id.dot1);
        dot2 = findViewById(R.id.dot2);
        dot3 = findViewById(R.id.dot3);
        dot4 = findViewById(R.id.dot4);

        if (savedPin == null) {
            isSettingUpPin = true;
            txtPinTitle.setText("Yeni PIN kod təyin edin");
            if (txtSifreniUnutdum != null) {
                txtSifreniUnutdum.setVisibility(View.GONE);
            }
        } else {
            isSettingUpPin = false;
            txtPinTitle.setText("Şifrəni daxil et");
            if (txtSifreniUnutdum != null) {
                txtSifreniUnutdum.setVisibility(View.VISIBLE);
            }
        }

        if (txtSifreniUnutdum != null) {
            txtSifreniUnutdum.setOnClickListener(v -> {
                SharedPreferences.Editor editor = prefs.edit();
                editor.remove("userPin");
                editor.apply();

                isSettingUpPin = true;
                birinciDaxilEdilenPin = "";
                daxilEdilenKod = "";
                txtPinTitle.setText("Yeni PIN kod təyin edin");
                txtSifreniUnutdum.setVisibility(View.GONE);
                noqtalariYenila();
                Toast.makeText(PinKodActivity.this, "Köhnə PIN sıfırlandı. Yeni şifrə təyin edin.", Toast.LENGTH_SHORT).show();
            });
        }

        noqtalariYenila();
        setupRaqamDuymalari();

        ImageButton btnDelete = findViewById(R.id.btnDelete);
        if (btnDelete != null) {
            btnDelete.setOnClickListener(v -> raqamSil());
        }

        View btnBack = findViewById(R.id.btnBack);
        if (btnBack != null) {
            btnBack.setOnClickListener(v -> finish());
        }
    }

    private void setupRaqamDuymalari() {
        int[] duymeIdleri = {
                R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4,
                R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9
        };

        for (int id : duymeIdleri) {
            TextView btn = findViewById(id);
            if (btn != null) {
                btn.setOnClickListener(v -> {
                    String raqam = btn.getText().toString();
                    raqamAlaveEt(raqam);
                });
            }
        }
    }

    private void raqamAlaveEt(String raqam) {
        if (daxilEdilenKod.length() < 4) {
            daxilEdilenKod += raqam;
            noqtalariYenila();

            if (daxilEdilenKod.length() == 4) {
                if (isSettingUpPin) {
                    pinQurasdirmaMentiqi();
                } else {
                    pinGirisMentiqi();
                }
            }
        }
    }

    private void pinQurasdirmaMentiqi() {
        if (birinciDaxilEdilenPin.isEmpty()) {
            birinciDaxilEdilenPin = daxilEdilenKod;
            daxilEdilenKod = "";
            txtPinTitle.setText("PIN kodu təsdiqləmək üçün yenidən daxil edin");
            noqtalariYenila();
        } else {
            if (daxilEdilenKod.equals(birinciDaxilEdilenPin)) {
                SharedPreferences.Editor editor = prefs.edit();
                editor.putString("userPin", daxilEdilenKod);
                editor.putBoolean("isLoggedIn", true);
                editor.apply();

                Toast.makeText(this, "PIN kod uğurla təyin edildi!", Toast.LENGTH_SHORT).show();

                Intent intent = new Intent(PinKodActivity.this, esasSehife.class);
                startActivity(intent);
                finish();
            } else {
                Toast.makeText(this, "PIN-lər üst-üstə düşmür! Yenidən başlayın.", Toast.LENGTH_SHORT).show();
                birinciDaxilEdilenPin = "";
                daxilEdilenKod = "";
                txtPinTitle.setText("Yeni PIN kod təyin edin");
                noqtalariYenila();
            }
        }
    }

    private void pinGirisMentiqi() {
        String savedPin = prefs.getString("userPin", "");
        if (daxilEdilenKod.equals(savedPin)) {
            Toast.makeText(this, "Giriş uğurludur!", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(PinKodActivity.this, esasSehife.class);
            startActivity(intent);
            finish();
        } else {
            Toast.makeText(this, "Şifrə səhvdir!", Toast.LENGTH_SHORT).show();
            daxilEdilenKod = "";
            noqtalariYenila();
        }
    }

    private void raqamSil() {
        if (daxilEdilenKod.length() > 0) {
            daxilEdilenKod = daxilEdilenKod.substring(0, daxilEdilenKod.length() - 1);
            noqtalariYenila();
        }
    }

    private void noqtalariYenila() {
        int uzunluq = daxilEdilenKod.length();
        if (dot1 != null) dot1.setAlpha(uzunluq >= 1 ? 1.0f : 0.2f);
        if (dot2 != null) dot2.setAlpha(uzunluq >= 2 ? 1.0f : 0.2f);
        if (dot3 != null) dot3.setAlpha(uzunluq >= 3 ? 1.0f : 0.2f);
        if (dot4 != null) dot4.setAlpha(uzunluq >= 4 ? 1.0f : 0.2f);
    }
}