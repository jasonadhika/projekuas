package com.example.projekuas.entity;

import jakarta.persistence.Entity;

@Entity
public class Admin extends Orang {
    private long idAdmin;
    private String tugas;
    private String username;
    private String password;
    private boolean isLoggedIn;

    public Admin() {}

    public Admin(String nama, int umur, String alamat, long idAdmin, String tugas) {
        super(nama, umur, alamat);
        this.idAdmin = idAdmin;
        this.tugas = tugas;
    }
    
    public Admin(String nama, int umur, String alamat, long idAdmin, String tugas, String username, String password) {
        super(nama, umur, alamat);
        this.idAdmin = idAdmin;
        this.tugas = tugas;
        this.username = username;
        this.password = password;
        this.isLoggedIn = false;
    }

    public long getIdAdmin() { return idAdmin; }
    public void setIdAdmin(long idAdmin) { this.idAdmin = idAdmin; }
    public String getTugas() { return tugas; }
    public void setTugas(String tugas) { this.tugas = tugas; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public boolean isLoggedIn() { return isLoggedIn; }
    public void setLoggedIn(boolean loggedIn) { isLoggedIn = loggedIn; }
    
    @Override
    public void getIdentitas() {
        System.out.println("Admin: " + getNama() + " | Umur: " + getUmur() + " | Alamat: " + getAlamat() + " | ID: " + idAdmin + " | Tugas: " + tugas);
    }
}