package com.laman.myapp;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class PersonalDetailsFragment extends Fragment {

    // Bütün TextView-ləri təyin edirik
    private TextView tvAd, tvSoyad, tvCins, tvMilliyet, tvDogumTarixi, tvDogumYeri,
            tvIsNomresi, tvBal, tvTel, tvQeydiyyatYeri, tvUnvan, tvMezunYer,
            tvAtaAd, tvAtaIs, tvAtaTel, tvAnaAd, tvAnaIs, tvAnaTel;

    private DatabaseReference mDatabase;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_personal_details, container, false);

        // İD-ləri bağlayırıq
        tvAd = view.findViewById(R.id.tvAd);
        tvSoyad = view.findViewById(R.id.tvSoyad);
        tvCins = view.findViewById(R.id.tvCins);
        tvMilliyet = view.findViewById(R.id.tvMilliyet);
        tvDogumTarixi = view.findViewById(R.id.tvDogumTarixi);
        tvDogumYeri = view.findViewById(R.id.tvDogumYeri);
        tvIsNomresi = view.findViewById(R.id.tvIsNomresi);
        tvBal = view.findViewById(R.id.tvBal);
        tvTel = view.findViewById(R.id.tvTel);
        tvQeydiyyatYeri = view.findViewById(R.id.tvQeydiyyatYeri);
        tvUnvan = view.findViewById(R.id.tvUnvan);
        tvMezunYer = view.findViewById(R.id.tvMezunYer);
        tvAtaAd = view.findViewById(R.id.tvAtaAd);
        tvAtaIs = view.findViewById(R.id.tvAtaIs);
        tvAtaTel = view.findViewById(R.id.tvAtaTel);
        tvAnaAd = view.findViewById(R.id.tvAnaAd);
        tvAnaIs = view.findViewById(R.id.tvAnaIs);
        tvAnaTel = view.findViewById(R.id.tvAnaTel);

        mDatabase = FirebaseDatabase.getInstance().getReference("Telebeler");

        if (FirebaseAuth.getInstance().getCurrentUser() != null) {
            String userId = FirebaseAuth.getInstance().getCurrentUser().getUid();

            mDatabase.child(userId).addListenerForSingleValueEvent(new ValueEventListener() {
                @Override
                public void onDataChange(@NonNull DataSnapshot snapshot) {
                    if (snapshot.exists()) {
                        Telebe t = snapshot.getValue(Telebe.class);
                        if (t != null) {
                            tvAd.setText("Ad: " + t.ad);
                            tvSoyad.setText("Soyad: " + t.soyad);
                            tvCins.setText("Cins: " + t.cins);
                            tvMilliyet.setText("Milliyyət: " + t.milliyyet);
                            tvDogumTarixi.setText("Doğum Tarixi: " + t.dogumTarixi);
                            tvDogumYeri.setText("Doğulduğu Yer: " + t.dogumYeri);
                            tvIsNomresi.setText("İş Nömrəsi: " + t.isNomresi);
                            tvBal.setText("Bal: " + t.bal);
                            tvTel.setText("Mobil: " + t.tel);
                            tvQeydiyyatYeri.setText("Qeydiyyat Yeri: " + t.qeydiyyatYeri);
                            tvUnvan.setText("Ünvan: " + t.unvan);
                            tvMezunYer.setText("Məzun Olduğu Yer: " + t.mezunYer);
                            tvAtaAd.setText("Ata Adı: " + t.ataAd);
                            tvAtaIs.setText("Ata İş Yeri: " + t.ataIs);
                            tvAtaTel.setText("Ata Tel: " + t.ataTel);
                            tvAnaAd.setText("Ana Adı: " + t.anaAd);
                            tvAnaIs.setText("Ana İş Yeri: " + t.anaIs);
                            tvAnaTel.setText("Ana Tel: " + t.anaTel);
                        }
                    }
                }

                @Override
                public void onCancelled(@NonNull DatabaseError error) {
                    Toast.makeText(getContext(), "Xəta: " + error.getMessage(), Toast.LENGTH_SHORT).show();
                }
            });
        }

        return view;
    }
}