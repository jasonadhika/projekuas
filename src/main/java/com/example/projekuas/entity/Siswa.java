package com.example.projekuas.entity;

import jakarta.persistence.Entity;

@Entity
public class Siswa extends Orang {
    private long NIS;
    private double nilai;

    public Siswa() {}

    public Siswa(String nama, int umur, String alamat, long NIS, double nilai) {
        super(nama, umur, alamat);
        this.NIS = NIS;
        this.nilai = nilai;
    }

    public long getNIS() { return NIS; }
    public void setNIS(long NIS) { this.NIS = NIS; }
    public double getNilai() { return nilai; }
    public void setNilai(double nilai) { this.nilai = nilai; }
    
    @Override
    public void getIdentitas() {
        System.out.println("Siswa: " + getNama() + " | Umur: " + getUmur() + " | Alamat: " + getAlamat() + " | NIS: " + NIS + " | Nilai: " + nilai);
    }
}