package com.nadella.beacukai;

import com.nadella.beacukai.model.User;
import com.nadella.beacukai.model.Logistik;
import com.nadella.beacukai.repository.UserRepository;
import com.nadella.beacukai.repository.LogistikRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

@Component
public class DataSeeder implements CommandLineRunner {

    private final UserRepository userRepository;
    private final LogistikRepository logistikRepository;
    private final PasswordEncoder passwordEncoder;

    public DataSeeder(UserRepository userRepository,
            LogistikRepository logistikRepository,
            PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.logistikRepository = logistikRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("=== DataSeeder Started ===");

        // Seed Users
        if (userRepository.count() == 0) {
            User admin = new User();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setEmail("admin@nadella.beacukai.go.id");
            admin.setRoles(Arrays.asList("ROLE_ADMIN_NADELLA", "ROLE_PETUGAS_BEACUKAI"));

            User petugas = new User();
            petugas.setUsername("petugas");
            petugas.setPassword(passwordEncoder.encode("petugas123"));
            petugas.setEmail("petugas@nadella.beacukai.go.id");
            petugas.setRoles(Arrays.asList("ROLE_PETUGAS_BEACUKAI"));

            userRepository.saveAll(Arrays.asList(admin, petugas));
            System.out.println("✓ Users seeded: admin/admin123 & petugas/petugas123");
        } else {
            System.out.println("✓ Users already exist in database");
        }

        // Seed Logistik Data
        if (logistikRepository.count() == 0) {
            List<Logistik> logistikList = Arrays.asList(
                    createLogistik("NDL-BC-2045-2025", "Laptop & Tablet", "Impor", "China",
                            "Tanjung Priok", "Hijau", "Selesai", "admin"),
                    createLogistik("NDL-BC-2046-2025", "Kain Sutra", "Impor", "Vietnam",
                            "Tanjung Perak", "Kuning", "Proses", "admin"),
                    createLogistik("NDL-BC-2047-2025", "Minyak Kelapa Sawit", "Ekspor", "Malaysia",
                            "Belawan", "Hijau", "Selesai", "petugas"),
                    createLogistik("NDL-BC-2048-2025", "Suku Cadang Mobil", "Impor", "Jepang",
                            "Tanjung Priok", "Hijau", "Selesai", "admin"),
                    createLogistik("NDL-BC-2049-2025", "Obat-obatan", "Ekspor", "Singapura",
                            "Ngurah Rai", "Kuning", "Proses", "petugas"),
                    createLogistik("NDL-BC-2050-2025", "Smartphone", "Impor", "Korea Selatan",
                            "Tanjung Priok", "Merah", "Ditolak", "admin"),
                    createLogistik("NDL-BC-2051-2025", "Kopi Arabika", "Ekspor", "Amerika Serikat",
                            "Soekarno-Hatta", "Hijau", "Selesai", "petugas"),
                    createLogistik("NDL-BC-2052-2025", "Mesin Industri", "Impor", "Jerman",
                            "Tanjung Perak", "Kuning", "Proses", "admin")
            );

            logistikRepository.saveAll(logistikList);
            System.out.println("✓ Logistik data seeded: " + logistikList.size() + " records");
        } else {
            System.out.println("✓ Logistik data already exists: " + logistikRepository.count() + " records");
        }

    }

    private Logistik createLogistik(String kode, String nama, String jenis,
            String negara, String pelabuhan, String jalur,
            String status, String createdBy) {
        Logistik logistik = new Logistik();
        logistik.setKodeLogistikNadella(kode);
        logistik.setNamaBarang(nama);
        logistik.setJenisKegiatan(jenis);
        logistik.setNegaraAsalTujuan(negara);
        logistik.setPelabuhanBandaraNadella(pelabuhan);
        logistik.setJalurPemeriksaan(jalur);
        logistik.setStatusKepabeanan(status);
        logistik.setTanggalPendaftaran(LocalDate.now().minusDays((int) (Math.random() * 30)));
        logistik.setEmailPetugas(createdBy + "@nadella.beacukai.go.id");
        logistik.setCreatedBy(createdBy);
        logistik.setCreatedAt(LocalDate.now());

        if (status.equals("Selesai")) {
            logistik.setNomorDokumen(String.format("%012d", (int) (Math.random() * 1000000000000L)));
        }

        // Tambahkan keterangan berdasarkan jalur
        switch (jalur) {
            case "Hijau":
                logistik.setKeterangan("Lolos pemeriksaan cepat, dokumen lengkap");
                break;
            case "Kuning":
                logistik.setKeterangan("Perlu verifikasi dokumen tambahan");
                break;
            case "Merah":
                logistik.setKeterangan("Pemeriksaan fisik dan dokumen menyeluruh");
                break;
        }

        return logistik;
    }
}
