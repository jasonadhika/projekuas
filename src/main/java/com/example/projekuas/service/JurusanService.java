package com.example.projekuas.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.projekuas.entity.Jurusan;
import com.example.projekuas.repository.JurusanRepository;

@Service
public class JurusanService {
    
    @Autowired
    private JurusanRepository jurusanRepository;
    
    public List<Jurusan> getAllJurusan() {
        return jurusanRepository.findAll();
    }
    
    public Jurusan getJurusanById(Long id) {
        return jurusanRepository.findById(id).orElse(null);
    }
    
    public Jurusan saveJurusan(Jurusan jurusan) {
        return jurusanRepository.save(jurusan);
    }
    
    public void deleteJurusan(Long id) {
        jurusanRepository.deleteById(id);
    }
}