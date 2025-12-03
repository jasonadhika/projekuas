package com.example.projekuas.entity;

import jakarta.persistence.Entity;

@Entity
public class IPS extends Jurusan {
    private String jumlahRuangDiskusi;
    private String peralatanFasilitas;
    private String peminatanSosiologi;
    private String peminatanEkonomi;
    private String peminatanGeografi;

    public IPS() {}

    public IPS(String namaJurusan, int angkatan, int kapasitasMaks, int jumlahSiswa, int jumlahGuru, String mapelUtama, String jamMulai, String jamSelesai,
               String jumlahRuangDiskusi, String peralatanFasilitas, String peminatanSosiologi, String peminatanEkonomi, String peminatanGeografi) {
        super(namaJurusan, angkatan, kapasitasMaks, jumlahSiswa, jumlahGuru, mapelUtama, jamMulai, jamSelesai);
        this.jumlahRuangDiskusi = jumlahRuangDiskusi;
        this.peralatanFasilitas = peralatanFasilitas;
        this.peminatanSosiologi = peminatanSosiologi;
        this.peminatanEkonomi = peminatanEkonomi;
        this.peminatanGeografi = peminatanGeografi;
    }

    public String getJumlahRuangDiskusi() { return jumlahRuangDiskusi; }
    public void setJumlahRuangDiskusi(String jumlahRuangDiskusi) { this.jumlahRuangDiskusi = jumlahRuangDiskusi; }
    public String getPeralatanFasilitas() { return peralatanFasilitas; }
    public void setPeralatanFasilitas(String peralatanFasilitas) { this.peralatanFasilitas = peralatanFasilitas; }
    public String getPeminatanSosiologi() { return peminatanSosiologi; }
    public void setPeminatanSosiologi(String peminatanSosiologi) { this.peminatanSosiologi = peminatanSosiologi; }
    public String getPeminatanEkonomi() { return peminatanEkonomi; }
    public void setPeminatanEkonomi(String peminatanEkonomi) { this.peminatanEkonomi = peminatanEkonomi; }
    public String getPeminatanGeografi() { return peminatanGeografi; }
    public void setPeminatanGeografi(String peminatanGeografi) { this.peminatanGeografi = peminatanGeografi; }
}