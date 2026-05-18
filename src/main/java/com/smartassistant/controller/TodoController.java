package com.smartassistant.controller;

import com.smartassistant.dto.TodoRequest;
import com.smartassistant.dto.TodoResponse;
import com.smartassistant.service.TodoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/todos")
public class TodoController {

    private final TodoService todoService;

    public TodoController(TodoService todoService) {
        this.todoService = todoService;
    }

    // সব todos fetch করবে
    @GetMapping
    public List<TodoResponse> getAllTodos() {
        return todoService.getAllTodos();
    }

    // নতুন todo create করবে (manual)
    @PostMapping
    public TodoResponse createTodo(@RequestBody TodoRequest request) {
        return todoService.createTodo(request);
    }

    // নির্দিষ্ট todo complete করবে
    @PutMapping("/{id}/complete")
    public TodoResponse completeTodo(@PathVariable Long id) {
        return todoService.completeTodo(id);
    }
}
