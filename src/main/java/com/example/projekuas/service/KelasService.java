package com.example.projekuas.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.projekuas.entity.Kelas;
import com.example.projekuas.entity.Siswa;
import com.example.projekuas.repository.KelasRepository;

@Service
public class KelasService {
    
    @Autowired
    private KelasRepository kelasRepository;
    
    @Autowired
    private SiswaService siswaService;
    
    public List<Kelas> getAllKelas() {
        return kelasRepository.findAll();
    }
    
    public Kelas getKelasById(Long id) {
        return kelasRepository.findById(id).orElse(null);
    }
    
    public Kelas saveKelas(Kelas kelas) {
        return kelasRepository.save(kelas);
    }
    
    public void deleteKelas(Long id) {
        kelasRepository.deleteById(id);
    }
    
    @Transactional
    public Kelas addSiswaToKelas(Long kelasId, Long siswaId) {
        Kelas kelas = kelasRepository.findById(kelasId).orElse(null);
        Siswa siswa = siswaService.getSiswaById(siswaId);
        
        if (kelas != null && siswa != null) {
            if (!kelas.containsSiswa(siswa)) {
                kelas.addSiswa(siswa);
                return kelasRepository.save(kelas);
            }
        }
        return kelas;
    }
    
    @Transactional
    public Kelas removeSiswaFromKelas(Long kelasId, Long siswaId) {
        Kelas kelas = kelasRepository.findById(kelasId).orElse(null);
        Siswa siswa = siswaService.getSiswaById(siswaId);
        
        if (kelas != null && siswa != null) {
            kelas.removeSiswa(siswa);
            return kelasRepository.save(kelas);
        }
        return kelas;
    }
    
    public List<Siswa> getSiswaNotInKelas(Long kelasId) {
        Kelas kelas = getKelasById(kelasId);
        List<Siswa> semuaSiswa = siswaService.getAllSiswa();
        
        return semuaSiswa.stream()
                .filter(siswa -> !kelas.containsSiswa(siswa))
                .toList();
    }
}