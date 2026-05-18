package com.smartassistant.dto;

import java.time.LocalDateTime;

public class TodoResponse {
    private Long id;
    private String title;
    private LocalDateTime datetime;
    private boolean completed;

    public TodoResponse() {
    }

    public TodoResponse(Long id, String title, LocalDateTime datetime, boolean completed) {
        this.id = id;
        this.title = title;
        this.datetime = datetime;
        this.completed = completed;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }
}
