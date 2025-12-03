package com.example.projekuas.service;

import com.example.projekuas.entity.Siswa;
import com.example.projekuas.repository.SiswaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class SiswaService {
    
    @Autowired
    private SiswaRepository siswaRepository;
    
    public List<Siswa> getAllSiswa() {
        return siswaRepository.findAll();
    }
    
    public Siswa getSiswaById(Long id) {
        return siswaRepository.findById(id).orElse(null);
    }
    
    public Siswa saveSiswa(Siswa siswa) {
        return siswaRepository.save(siswa);
    }
    
    public void deleteSiswa(Long id) {
        siswaRepository.deleteById(id);
    }
}