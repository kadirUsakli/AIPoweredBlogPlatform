package com.proje.blog.service;

public interface IAIService {

    /**
     * Verilen başlık ve kategori adına göre blog içerik taslağı üretir.
     *
     * @param title        Blog yazısının başlığı
     * @param categoryName Blog yazısının kategorisi
     * @return Yapay zeka tarafından üretilen içerik taslağı
     */
    String generateContentSuggestion(String title, String categoryName);

    /**
     * Verilen blog içeriğine uygun SEO dostu başlık önerileri sunar.
     *
     * @param content Mevcut blog yazısı içeriği
     * @return Yapay zeka tarafından önerilen başlıklar
     */
    String suggestTitle(String content);
}
