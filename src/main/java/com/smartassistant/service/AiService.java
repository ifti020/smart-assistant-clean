package com.smartassistant.service;

import com.smartassistant.dto.AiResponse;
import com.smartassistant.util.PromptBuilder;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class AiService {

    private final ChatClient chatClient;

    public AiService(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    public AiResponse ask(String userMessage) {
        try {
            // Step 1: Prompt তৈরি করো
            String prompt = PromptBuilder.buildPrompt(userMessage);

            // Step 2: Groq LLM কে call করো
            String jsonResponse = chatClient.prompt(prompt).call().content();

            // Step 3: JSON → AiResponse এ parse করো
            return AiResponse.fromJson(jsonResponse);

        } catch (Exception e) {
            throw new RuntimeException("AI call failed", e);
        }
    }
}
