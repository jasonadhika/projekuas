package com.example.projekuas.service;

import com.example.projekuas.entity.Guru;
import com.example.projekuas.repository.GuruRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class GuruService {
    
    @Autowired
    private GuruRepository guruRepository;
    
    public List<Guru> getAllGuru() {
        return guruRepository.findAll();
    }
    
    public Guru getGuruById(Long id) {
        return guruRepository.findById(id).orElse(null);
    }
    
    public Guru saveGuru(Guru guru) {
        return guruRepository.save(guru);
    }
    
    public void deleteGuru(Long id) {
        guruRepository.deleteById(id);
    }
}