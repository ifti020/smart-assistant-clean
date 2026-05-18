package com.smartassistant.dto;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.time.LocalDateTime;

public class AiResponse {
    private String action;
    private String title;
    private LocalDateTime datetime;

    public AiResponse() {
    }

    public AiResponse(String action, String title, LocalDateTime datetime) {
        this.action = action;
        this.title = title;
        this.datetime = datetime;
    }

    public String getAction() {
        return action;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public LocalDateTime getDatetime() {
        return datetime;
    }

    public void setDatetime(LocalDateTime datetime) {
        this.datetime = datetime;
    }

    // JSON → AiResponse এ convert করার জন্য helper method
    public static AiResponse fromJson(String json) {
        try {
            ObjectMapper mapper = new ObjectMapper();
            return mapper.readValue(json, AiResponse.class);
        } catch (Exception e) {
            throw new RuntimeException("Failed to parse AI response", e);
        }
    }
}
