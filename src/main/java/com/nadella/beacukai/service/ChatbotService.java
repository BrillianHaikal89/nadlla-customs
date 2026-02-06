package com.nadella.beacukai.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.*;
import java.util.*;

@Service
public class ChatbotService {

    @Value("${chatbot.api.url:https://api.openai.com/v1/chat/completions}")
    private String apiUrl;

    @Value("${chatbot.api.key:}")
    private String apiKey;

    @Value("${chatbot.api.model:gpt-3.5-turbo}")
    private String model;

    private final RestTemplate restTemplate;

    public ChatbotService() {
        this.restTemplate = new RestTemplate();
    }

    public String getAnswer(String question) {
        try {
            // Jika API key tidak diset, gunakan jawaban default
            if (apiKey == null || apiKey.isEmpty()) {
                return getDefaultAnswer(question);
            }

            // Persiapan headers
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.setBearerAuth(apiKey);

            // Persiapan body request
            Map<String, Object> requestBody = new HashMap<>();
            requestBody.put("model", model);

            List<Map<String, String>> messages = new ArrayList<>();

            // System message untuk konteks Bea Cukai
            Map<String, String> systemMessage = new HashMap<>();
            systemMessage.put("role", "system");
            systemMessage.put("content", "Anda adalah chatbot Bea Cukai Nadella. "
                    + "Jawab pertanyaan tentang: "
                    + "1. Jalur pemeriksaan (Hijau, Kuning, Merah) "
                    + "2. Proses impor dan ekspor "
                    + "3. Dokumen kepabeanan "
                    + "4. Peraturan Bea Cukai Indonesia "
                    + "Gunakan bahasa Indonesia yang formal dan jelas.");

            messages.add(systemMessage);

            // User message
            Map<String, String> userMessage = new HashMap<>();
            userMessage.put("role", "user");
            userMessage.put("content", question);
            messages.add(userMessage);

            requestBody.put("messages", messages);
            requestBody.put("temperature", 0.7);
            requestBody.put("max_tokens", 500);

            // Kirim request
            HttpEntity<Map<String, Object>> entity = new HttpEntity<>(requestBody, headers);
            ResponseEntity<Map> response = restTemplate.exchange(
                    apiUrl, HttpMethod.POST, entity, Map.class);

            // Parse response
            if (response.getStatusCode() == HttpStatus.OK && response.getBody() != null) {
                Map<String, Object> body = response.getBody();
                List<Map<String, Object>> choices = (List<Map<String, Object>>) body.get("choices");
                if (choices != null && !choices.isEmpty()) {
                    Map<String, Object> message = (Map<String, Object>) choices.get(0).get("message");
                    return (String) message.get("content");
                }
            }

            return getDefaultAnswer(question);

        } catch (Exception e) {
            e.printStackTrace();
            return getDefaultAnswer(question);
        }
    }

    private String getDefaultAnswer(String question) {
        question = question.toLowerCase();

        if (question.contains("jalur") && question.contains("hijau")) {
            return "Jalur Hijau di Bea Cukai Nadella adalah jalur pemeriksaan tanpa pemeriksaan fisik.\n"
                    + "Barang dapat langsung dikeluarkan setelah: \n"
                    + "1. Pembayaran bea masuk dan PPN\n"
                    + "2. Verifikasi dokumen lengkap\n"
                    + "3. Tidak ada indikasi pelanggaran\n"
                    + "Jalur ini untuk importir dengan track record baik.";
        } else if (question.contains("jalur") && question.contains("kuning")) {
            return "Jalur Kuning di Bea Cukai Nadella memerlukan pemeriksaan dokumen secara mendalam.\n"
                    + "Proses: \n"
                    + "1. Dokumen diperiksa oleh petugas\n"
                    + "2. Verifikasi data dan perhitungan bea\n"
                    + "3. Jika dokumen lengkap, barang dapat dikeluarkan\n"
                    + "4. Jika ada ketidaksesuaian, masuk jalur merah";
        } else if (question.contains("jalur") && question.contains("merah")) {
            return "Jalur Merah di Bea Cukai Nadella memerlukan pemeriksaan fisik dan dokumen.\n"
                    + "Proses: \n"
                    + "1. Pemeriksaan fisik barang di gudang\n"
                    + "2. Pemeriksaan dokumen lengkap\n"
                    + "3. Sampling jika diperlukan\n"
                    + "4. Verifikasi nilai dan klasifikasi barang\n"
                    + "Barang dengan risiko tinggi biasanya masuk jalur ini.";
        } else if (question.contains("impor")) {
            return "Proses impor melalui Bea Cukai Nadella: \n"
                    + "1. Pendaftaran di sistem Nadella\n"
                    + "2. Pengajuan dokumen (PIB, invoice, packing list)\n"
                    + "3. Pembayaran bea masuk, PPN, PPh\n"
                    + "4. Pemeriksaan sesuai jalur (Hijau/Kuning/Merah)\n"
                    + "5. Pengeluaran barang\n"
                    + "Waktu proses: 1-7 hari tergantung jalur.";
        } else if (question.contains("ekspor")) {
            return "Proses ekspor melalui Bea Cukai Nadella: \n"
                    + "1. Pendaftaran Pemberitahuan Ekspor Barang (PEB)\n"
                    + "2. Dokumen: invoice, packing list, sertifikat\n"
                    + "3. Pemeriksaan fisik (jika diperlukan)\n"
                    + "4. Penerbitan NPE (Nota Pemberitahuan Ekspor)\n"
                    + "5. Pengapalan barang\n"
                    + "Bea Cukai Nadella memberikan kemudahan ekspor untuk UMKM.";
        } else if (question.contains("dokumen")) {
            return "Dokumen kepabeanan yang diperlukan: \n"
                    + "IMPOR:\n"
                    + "- Pemberitahuan Impor Barang (PIB)\n"
                    + "- Invoice dan Packing List\n"
                    + "- Bill of Lading/Air Waybill\n"
                    + "- Surat keterangan asal (jika ada)\n"
                    + "- Izin khusus (jika diperlukan)\n\n"
                    + "EKSPOR:\n"
                    + "- Pemberitahuan Ekspor Barang (PEB)\n"
                    + "- Invoice dan Packing List\n"
                    + "- Sertifikat (kesehatan, mutu, dll)\n"
                    + "- Izin ekspor (jika diperlukan)";
        } else {
            return "Terima kasih atas pertanyaan Anda mengenai Bea Cukai Nadella.\n"
                    + "Saya adalah chatbot yang siap membantu Anda dengan informasi tentang:\n"
                    + "1. Jalur pemeriksaan (Hijau, Kuning, Merah)\n"
                    + "2. Proses impor dan ekspor\n"
                    + "3. Dokumen kepabeanan\n"
                    + "4. Peraturan dan tarif bea masuk\n\n"
                    + "Silakan tanyakan hal spesifik yang ingin Anda ketahui.";
        }
    }
}
