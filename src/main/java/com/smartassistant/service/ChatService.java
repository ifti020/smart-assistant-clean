package com.smartassistant.service;

import com.smartassistant.dto.ChatResponse;
import com.smartassistant.dto.AiResponse;
import com.smartassistant.dto.TodoRequest;
import org.springframework.stereotype.Service;

@Service
public class ChatService {

    private final AiService aiService;
    private final TodoService todoService;

    public ChatService(AiService aiService, TodoService todoService) {
        this.aiService = aiService;
        this.todoService = todoService;
    }

    public ChatResponse processMessage(String message) {
        // Step 1: AI call
        AiResponse aiResponse = aiService.ask(message);

        // Step 2: Action detection
        if ("CREATE_TODO".equalsIgnoreCase(aiResponse.getAction())) {
            // Step 3: Map AI response → TodoRequest
            TodoRequest todoRequest = new TodoRequest(aiResponse.getTitle(), aiResponse.getDatetime());

            // Step 4: Save todo
            todoService.createTodo(todoRequest);

            // Step 5: Return success response
            return new ChatResponse(true, "Todo created successfully");
        }

        // Default fallback
        return new ChatResponse(false, "No valid action detected");
    }
}
