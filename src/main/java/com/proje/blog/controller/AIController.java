package com.proje.blog.controller;

import com.proje.blog.service.IAIService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/rest/api/ai")
@CrossOrigin // Frontend ile backend farklı portlarda çalışırsa CORS hatası oluşmasını engeller
public class AIController {

    @Autowired
    private IAIService aiService;

    // Frontend'den başlık ve kategori adını alıp yapay zekaya gönderir
    @PostMapping("/suggest-content")
    public ResponseEntity<?> suggestContent(@RequestBody Map<String, String> request) {
        String title = request.get("title");
        String categoryName = request.get("categoryName");

        if (title == null || title.trim().isEmpty()) {
            return ResponseEntity.badRequest().body(Map.of("error", "İçerik önerisi alabilmek için önce bir başlık yazmalısınız!"));
        }

        try {
            String suggestion = aiService.generateContentSuggestion(title, categoryName);
            return ResponseEntity.ok(Map.of("suggestion", suggestion));
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(Map.of("error", "Yapay zeka modeline bağlanırken hata oluştu: " + e.getMessage()));
        }
    }

    // Frontend'den mevcut blog içeriğini alıp yapay zekadan başlık önerisi ister
    @PostMapping("/suggest-title")
    public ResponseEntity<?> suggestTitle(@RequestBody Map<String, String> request) {
        String content = request.get("content");

        if (content == null || content.trim().isEmpty()) {
            return ResponseEntity.badRequest().body(Map.of("error", "Başlık önerisi alabilmek için içerik alanı boş olamaz!"));
        }

        try {
            String titles = aiService.suggestTitle(content);
            return ResponseEntity.ok(Map.of("titles", titles));
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(Map.of("error", "Yapay zeka modeline bağlanırken hata oluştu: " + e.getMessage()));
        }
    }
}