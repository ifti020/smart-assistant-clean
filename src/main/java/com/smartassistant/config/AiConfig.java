package com.smartassistant.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.ai.openai.OpenAiChatClient;

@Configuration
public class AiConfig {

    private final OpenAiChatClient chatClient;

    public AiConfig(OpenAiChatClient chatClient) {
        this.chatClient = chatClient;
    }

    @Bean
    public OpenAiChatClient openAiChatClient() {
        return chatClient;
    }
}
