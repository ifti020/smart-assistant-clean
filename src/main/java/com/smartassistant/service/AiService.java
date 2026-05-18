package com.smartassistant.service;

import com.smartassistant.dto.AiResponse;
import com.smartassistant.util.PromptBuilder;
import org.springframework.ai.openai.OpenAiChatClient;
import org.springframework.stereotype.Service;

@Service
public class AiService {

    private final OpenAiChatClient chatClient;

    public AiService(OpenAiChatClient chatClient) {
        this.chatClient = chatClient;
    }

    public AiResponse ask(String userMessage) {
        try {
            // Step 1: Prompt তৈরি করো
            String prompt = PromptBuilder.buildPrompt(userMessage);

            // Step 2: Groq LLM কে call করো
            String jsonResponse = chatClient.call(prompt);

            // Step 3: JSON → AiResponse এ parse করো
            return AiResponse.fromJson(jsonResponse);

        } catch (Exception e) {
            throw new RuntimeException("AI call failed", e);
        }
    }
}
