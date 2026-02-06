package com.nadella.beacukai.service;

import com.nadella.beacukai.model.Logistik;
import com.nadella.beacukai.repository.LogistikRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class LogistikService {

    private final LogistikRepository logistikRepository;

    public LogistikService(LogistikRepository logistikRepository) {
        this.logistikRepository = logistikRepository;
    }

    public Logistik save(Logistik logistik) {
        return logistikRepository.save(logistik);
    }

    public List<Logistik> findAll() {
        return logistikRepository.findAll();
    }

    public Optional<Logistik> findById(String id) {
        return logistikRepository.findById(id);
    }

    public Optional<Logistik> findByKode(String kode) {
        return logistikRepository.findByKodeLogistikNadella(kode);
    }

    public List<Logistik> searchByKode(String kode) {
        if (kode == null || kode.trim().isEmpty()) {
            return findAll();
        }
        return logistikRepository.findByKodeLogistikNadellaContaining(kode);
    }

    public void deleteById(String id) {
        logistikRepository.deleteById(id);
    }

    public long countByJenis(String jenis) {
        return logistikRepository.countByJenisKegiatan(jenis);
    }

    public long countByJalur(String jalur) {
        return logistikRepository.countByJalurPemeriksaan(jalur);
    }

    public long countAll() {
        return logistikRepository.count();
    }

    public boolean existsByKode(String kode) {
        return logistikRepository.findByKodeLogistikNadella(kode).isPresent();
    }
}
