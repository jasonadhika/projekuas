package com.example.projekuas.entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;

@Entity
public class Kelas {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String namaKelas;
    
    @ManyToOne
    @JoinColumn(name = "wali_kelas_id")
    private Guru waliKelas;
    
    @ManyToOne
    @JoinColumn(name = "jurusan_id")
    private Jurusan jurusan;
    
    @ManyToMany
    @JoinTable(
        name = "kelas_siswa",
        joinColumns = @JoinColumn(name = "kelas_id"),
        inverseJoinColumns = @JoinColumn(name = "siswa_id")
    )
    private List<Siswa> daftarSiswa = new ArrayList<>();

    public Kelas() {}

    public Kelas(String namaKelas, Jurusan jurusan, Guru waliKelas) {
        this.namaKelas = namaKelas;
        this.jurusan = jurusan;
        this.waliKelas = waliKelas;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNamaKelas() { return namaKelas; }
    public void setNamaKelas(String namaKelas) { this.namaKelas = namaKelas; }
    public Guru getWaliKelas() { return waliKelas; }
    public void setWaliKelas(Guru waliKelas) { this.waliKelas = waliKelas; }
    public Jurusan getJurusan() { return jurusan; }
    public void setJurusan(Jurusan jurusan) { this.jurusan = jurusan; }
    public List<Siswa> getDaftarSiswa() { return daftarSiswa; }
    public void setDaftarSiswa(List<Siswa> daftarSiswa) { this.daftarSiswa = daftarSiswa; }
    
    public void addSiswa(Siswa siswa) {
        if (!this.daftarSiswa.contains(siswa)) {
            this.daftarSiswa.add(siswa);
        }
    }
    
    public void removeSiswa(Siswa siswa) {
        this.daftarSiswa.remove(siswa);
    }
    
    public boolean containsSiswa(Siswa siswa) {
        return this.daftarSiswa.contains(siswa);
    }
}