package com.laman.myapp;

public class Telebe {
    // Bütün dəyişənləri public edirik ki, Firebase rahat oxusun
    public String ad, soyad, cins, milliyyet, dogumTarixi, dogumYeri, isNomresi, bal, tel, qeydiyyatYeri, unvan, mezunYer, ataAd, ataIs, ataTel, anaAd, anaIs, anaTel;

    // Boş konstruktor Firebase üçün mütləqdir!
    public Telebe() {
    }

    // Məlumatları doldurmaq üçün köməkçi konstruktor (istəyə bağlı)
    public Telebe(String ad, String soyad, String cins, String milliyyet, String dogumTarixi, String dogumYeri, String isNomresi, String bal, String tel, String qeydiyyatYeri, String unvan, String mezunYer, String ataAd, String ataIs, String ataTel, String anaAd, String anaIs, String anaTel) {
        this.ad = ad;
        this.soyad = soyad;
        this.cins = cins;
        this.milliyyet = milliyyet;
        this.dogumTarixi = dogumTarixi;
        this.dogumYeri = dogumYeri;
        this.isNomresi = isNomresi;
        this.bal = bal;
        this.tel = tel;
        this.qeydiyyatYeri = qeydiyyatYeri;
        this.unvan = unvan;
        this.mezunYer = mezunYer;
        this.ataAd = ataAd;
        this.ataIs = ataIs;
        this.ataTel = ataTel;
        this.anaAd = anaAd;
        this.anaIs = anaIs;
        this.anaTel = anaTel;
    }
}