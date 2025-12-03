package com.example.projekuas.entity;

import jakarta.persistence.Entity;

@Entity
public class IPA extends Jurusan {
    private int jumlahLab;
    private String peralatanLab;
    private String peminatanKimia;
    private String peminatanBiologi;
    private String peminatanFisika;

    public IPA() {}

    public IPA(String namaJurusan, int angkatan, int kapasitasMaks, int jumlahSiswa, int jumlahGuru, String mapelUtama, String jamMulai, String jamSelesai,
               int jumlahLab, String peralatanLab, String peminatanKimia, String peminatanBiologi, String peminatanFisika) {
        super(namaJurusan, angkatan, kapasitasMaks, jumlahSiswa, jumlahGuru, mapelUtama, jamMulai, jamSelesai);
        this.jumlahLab = jumlahLab;
        this.peralatanLab = peralatanLab;
        this.peminatanKimia = peminatanKimia;
        this.peminatanBiologi = peminatanBiologi;
        this.peminatanFisika = peminatanFisika;
    }

    public int getJumlahLab() { return jumlahLab; }
    public void setJumlahLab(int jumlahLab) { this.jumlahLab = jumlahLab; }
    public String getPeralatanLab() { return peralatanLab; }
    public void setPeralatanLab(String peralatanLab) { this.peralatanLab = peralatanLab; }
    public String getPeminatanKimia() { return peminatanKimia; }
    public void setPeminatanKimia(String peminatanKimia) { this.peminatanKimia = peminatanKimia; }
    public String getPeminatanBiologi() { return peminatanBiologi; }
    public void setPeminatanBiologi(String peminatanBiologi) { this.peminatanBiologi = peminatanBiologi; }
    public String getPeminatanFisika() { return peminatanFisika; }
    public void setPeminatanFisika(String peminatanFisika) { this.peminatanFisika = peminatanFisika; }
}