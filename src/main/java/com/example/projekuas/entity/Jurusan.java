package com.example.projekuas.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;

@Entity
@Inheritance(strategy = InheritanceType.JOINED)
public class Jurusan {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String namaJurusan;
    private int angkatan;
    private int kapasitasMaks;
    private int jumlahSiswa;
    private int jumlahGuru;
    private String mapelUtama;
    private String jamMulai;
    private String jamSelesai;

    public Jurusan() {}

    public Jurusan(String namaJurusan, int angkatan, int kapasitasMaks, int jumlahSiswa, int jumlahGuru, String mapelUtama, String jamMulai, String jamSelesai) {
        this.namaJurusan = namaJurusan;
        this.angkatan = angkatan;
        this.kapasitasMaks = kapasitasMaks;
        this.jumlahSiswa = jumlahSiswa;
        this.jumlahGuru = jumlahGuru;
        this.mapelUtama = mapelUtama;
        this.jamMulai = jamMulai;
        this.jamSelesai = jamSelesai;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNamaJurusan() { return namaJurusan; }
    public void setNamaJurusan(String namaJurusan) { this.namaJurusan = namaJurusan; }
    public int getAngkatan() { return angkatan; }
    public void setAngkatan(int angkatan) { this.angkatan = angkatan; }
    public int getKapasitasMaks() { return kapasitasMaks; }
    public void setKapasitasMaks(int kapasitasMaks) { this.kapasitasMaks = kapasitasMaks; }
    public int getJumlahSiswa() { return jumlahSiswa; }
    public void setJumlahSiswa(int jumlahSiswa) { this.jumlahSiswa = jumlahSiswa; }
    public int getJumlahGuru() { return jumlahGuru; }
    public void setJumlahGuru(int jumlahGuru) { this.jumlahGuru = jumlahGuru; }
    public String getMapelUtama() { return mapelUtama; }
    public void setMapelUtama(String mapelUtama) { this.mapelUtama = mapelUtama; }
    public String getJamMulai() { return jamMulai; }
    public void setJamMulai(String jamMulai) { this.jamMulai = jamMulai; }
    public String getJamSelesai() { return jamSelesai; }
    public void setJamSelesai(String jamSelesai) { this.jamSelesai = jamSelesai; }
}