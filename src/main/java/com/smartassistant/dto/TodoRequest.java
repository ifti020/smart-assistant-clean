package com.smartassistant.dto;

import java.time.LocalDateTime;

public class TodoRequest {
    private String title;
    private LocalDateTime datetime;

    public TodoRequest() {
    }

    public TodoRequest(String title, LocalDateTime datetime) {
        this.title = title;
        this.datetime = datetime;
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
}
