package com.nadella.beacukai.repository;

import com.nadella.beacukai.model.Logistik;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import java.util.List;
import java.util.Optional;

public interface LogistikRepository extends MongoRepository<Logistik, String> {

    Optional<Logistik> findByKodeLogistikNadella(String kode);

    @Query("{'kodeLogistikNadella': {$regex: ?0, $options: 'i'}}")
    List<Logistik> findByKodeLogistikNadellaContaining(String kode);

    List<Logistik> findByJenisKegiatan(String jenisKegiatan);

    List<Logistik> findByJalurPemeriksaan(String jalurPemeriksaan);

    @Query("{'namaBarang': {$regex: ?0, $options: 'i'}}")
    List<Logistik> findByNamaBarangContaining(String namaBarang);

    long countByJenisKegiatan(String jenisKegiatan);

    long countByJalurPemeriksaan(String jalurPemeriksaan);
}
