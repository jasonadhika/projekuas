package com.example.projekuas.entity;

import jakarta.persistence.Entity;

@Entity
public class Guru extends Orang {
    private long NIP;
    private String jadwalMengajar;

    public Guru() {}

    public Guru(String nama, int umur, String alamat, long NIP, String jadwalMengajar) {
        super(nama, umur, alamat);
        this.NIP = NIP;
        this.jadwalMengajar = jadwalMengajar;
    }

    public long getNIP() { return NIP; }
    public void setNIP(long NIP) { this.NIP = NIP; }
    public String getJadwalMengajar() { return jadwalMengajar; }
    public void setJadwalMengajar(String jadwalMengajar) { this.jadwalMengajar = jadwalMengajar; }
    
    @Override
    public void getIdentitas() {
        System.out.println("Guru: " + getNama() + " | Umur: " + getUmur() + " | Alamat: " + getAlamat() + " | NIP: " + NIP + " | Jadwal: " + jadwalMengajar);
    }
}