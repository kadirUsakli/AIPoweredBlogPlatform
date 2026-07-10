package com.proje.blog.service.impl;

import com.proje.blog.service.IAIService;
import dev.langchain4j.model.openai.OpenAiChatModel;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class AIServiceImpl implements IAIService {

    @Value("${langchain4j.open-ai.api-key}")
    private String apiKey;

    @Override
    public String generateContentSuggestion(String title, String categoryName) {
        OpenAiChatModel model = OpenAiChatModel.withApiKey(apiKey);

        String prompt = String.format(
                "Lütfen '%s' kategorisinde yer alan ve başlığı '%s' olan bir blog yazısı için detaylı bir taslak içerik üret.",
                categoryName, title
        );

        return model.generate(prompt);
    }

    @Override
    public String suggestTitle(String content) {
        OpenAiChatModel model = OpenAiChatModel.withApiKey(apiKey);

        String prompt = String.format(
                "Aşağıdaki blog içeriğine uygun, dikkat çekici ve SEO uyumlu 3 alternatif başlık önerir misin?\n\nİçerik:\n%s",
                content
        );

        return model.generate(prompt);
    }
}