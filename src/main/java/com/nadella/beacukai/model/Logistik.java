package com.nadella.beacukai.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.index.Indexed;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

@Document(collection = "logistik")
public class Logistik {

    @Id
    private String id;

    @NotBlank(message = "Kode Logistik wajib diisi")
    @Pattern(regexp = "^NDL-BC-\\d{4}-\\d{4}$",
            message = "Format Kode Logistik: NDL-BC-XXXX-YYYY (contoh: NDL-BC-2045-2025)")
    @Indexed(unique = true)
    private String kodeLogistikNadella;

    @NotBlank(message = "Nama barang wajib diisi")
    @Size(min = 2, max = 100, message = "Nama barang harus 2-100 karakter")
    private String namaBarang;

    @NotBlank(message = "Jenis kegiatan wajib diisi")
    @Pattern(regexp = "^(Impor|Ekspor)$", message = "Jenis kegiatan harus Impor atau Ekspor")
    private String jenisKegiatan;

    @NotBlank(message = "Negara asal/tujuan wajib diisi")
    @Size(min = 2, max = 50, message = "Negara harus 2-50 karakter")
    private String negaraAsalTujuan;

    @NotBlank(message = "Pelabuhan/Bandara wajib diisi")
    @Size(min = 2, max = 100, message = "Pelabuhan/Bandara harus 2-100 karakter")
    private String pelabuhanBandaraNadella;

    @NotBlank(message = "Jalur pemeriksaan wajib diisi")
    @Pattern(regexp = "^(Hijau|Kuning|Merah)$",
            message = "Jalur pemeriksaan harus Hijau, Kuning, atau Merah")
    private String jalurPemeriksaan;

    @NotBlank(message = "Status kepabeanan wajib diisi")
    @Pattern(regexp = "^(Pending|Proses|Selesai|Ditolak)$",
            message = "Status harus Pending, Proses, Selesai, atau Ditolak")
    private String statusKepabeanan;

    @NotNull(message = "Tanggal pendaftaran wajib diisi")
    @PastOrPresent(message = "Tanggal tidak boleh di masa depan")
    private LocalDate tanggalPendaftaran;

    @Pattern(regexp = "^$|^\\d{12}$",
            message = "Nomor dokumen harus 12 digit angka atau kosong")
    private String nomorDokumen;

    @NotBlank(message = "Email petugas wajib diisi")
    @Email(message = "Format email tidak valid")
    @Pattern(regexp = ".+@nadella\\.beacukai\\.go\\.id$",
            message = "Email harus menggunakan domain @nadella.beacukai.go.id")
    private String emailPetugas;

    @Size(max = 500, message = "Keterangan maksimal 500 karakter")
    private String keterangan;

    private String createdBy;
    private LocalDate createdAt;

    // Constructors
    public Logistik() {
        this.createdAt = LocalDate.now();
    }

    // Custom validation logic
    public boolean isValidForStatus() {
        if ("Selesai".equals(statusKepabeanan)) {
            return nomorDokumen != null && nomorDokumen.matches("\\d{12}");
        }
        return true;
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getKodeLogistikNadella() {
        return kodeLogistikNadella;
    }

    public void setKodeLogistikNadella(String kodeLogistikNadella) {
        this.kodeLogistikNadella = kodeLogistikNadella;
    }

    public String getNamaBarang() {
        return namaBarang;
    }

    public void setNamaBarang(String namaBarang) {
        this.namaBarang = namaBarang;
    }

    public String getJenisKegiatan() {
        return jenisKegiatan;
    }

    public void setJenisKegiatan(String jenisKegiatan) {
        this.jenisKegiatan = jenisKegiatan;
    }

    public String getNegaraAsalTujuan() {
        return negaraAsalTujuan;
    }

    public void setNegaraAsalTujuan(String negaraAsalTujuan) {
        this.negaraAsalTujuan = negaraAsalTujuan;
    }

    public String getPelabuhanBandaraNadella() {
        return pelabuhanBandaraNadella;
    }

    public void setPelabuhanBandaraNadella(String pelabuhanBandaraNadella) {
        this.pelabuhanBandaraNadella = pelabuhanBandaraNadella;
    }

    public String getJalurPemeriksaan() {
        return jalurPemeriksaan;
    }

    public void setJalurPemeriksaan(String jalurPemeriksaan) {
        this.jalurPemeriksaan = jalurPemeriksaan;
    }

    public String getStatusKepabeanan() {
        return statusKepabeanan;
    }

    public void setStatusKepabeanan(String statusKepabeanan) {
        this.statusKepabeanan = statusKepabeanan;
    }

    public LocalDate getTanggalPendaftaran() {
        return tanggalPendaftaran;
    }

    public void setTanggalPendaftaran(LocalDate tanggalPendaftaran) {
        this.tanggalPendaftaran = tanggalPendaftaran;
    }

    public String getNomorDokumen() {
        return nomorDokumen;
    }

    public void setNomorDokumen(String nomorDokumen) {
        this.nomorDokumen = nomorDokumen;
    }

    public String getEmailPetugas() {
        return emailPetugas;
    }

    public void setEmailPetugas(String emailPetugas) {
        this.emailPetugas = emailPetugas;
    }

    public String getKeterangan() {
        return keterangan;
    }

    public void setKeterangan(String keterangan) {
        this.keterangan = keterangan;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public LocalDate getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDate createdAt) {
        this.createdAt = createdAt;
    }

    // Helper methods
    public boolean isJalurHijau() {
        return "Hijau".equals(jalurPemeriksaan);
    }

    public boolean isJalurKuning() {
        return "Kuning".equals(jalurPemeriksaan);
    }

    public boolean isJalurMerah() {
        return "Merah".equals(jalurPemeriksaan);
    }

    public boolean isStatusSelesai() {
        return "Selesai".equals(statusKepabeanan);
    }

    public boolean isStatusProses() {
        return "Proses".equals(statusKepabeanan);
    }

    public boolean isStatusDitolak() {
        return "Ditolak".equals(statusKepabeanan);
    }

    @Override
    public String toString() {
        return "Logistik{"
                + "id='" + id + '\''
                + ", kodeLogistikNadella='" + kodeLogistikNadella + '\''
                + ", namaBarang='" + namaBarang + '\''
                + ", jenisKegiatan='" + jenisKegiatan + '\''
                + ", negaraAsalTujuan='" + negaraAsalTujuan + '\''
                + ", pelabuhanBandaraNadella='" + pelabuhanBandaraNadella + '\''
                + ", jalurPemeriksaan='" + jalurPemeriksaan + '\''
                + ", statusKepabeanan='" + statusKepabeanan + '\''
                + ", tanggalPendaftaran=" + tanggalPendaftaran
                + ", nomorDokumen='" + nomorDokumen + '\''
                + ", emailPetugas='" + emailPetugas + '\''
                + ", keterangan='" + keterangan + '\''
                + ", createdBy='" + createdBy + '\''
                + ", createdAt=" + createdAt
                + '}';
    }
}
