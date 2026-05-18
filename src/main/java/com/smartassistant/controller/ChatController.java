package com.smartassistant.controller;

import com.smartassistant.dto.ChatRequest;
import com.smartassistant.dto.ChatResponse;
import com.smartassistant.service.ChatService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/chat")
public class ChatController {

    private final ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    @PostMapping
    public ChatResponse processMessage(@RequestBody ChatRequest request) {
        return chatService.processMessage(request.getMessage());
    }
}
