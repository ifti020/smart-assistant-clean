package com.smartassistant.service;

import com.smartassistant.dto.TodoRequest;
import com.smartassistant.dto.TodoResponse;
import com.smartassistant.entity.Todo;
import com.smartassistant.repository.TodoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TodoService {

    private final TodoRepository todoRepository;

    public TodoService(TodoRepository todoRepository) {
        this.todoRepository = todoRepository;
    }

    // নতুন todo তৈরি করবে
    public TodoResponse createTodo(TodoRequest request) {
        Todo todo = new Todo();
        todo.setTitle(request.getTitle());
        todo.setDatetime(request.getDatetime());
        todo.setCompleted(false);

        todoRepository.save(todo);

        return new TodoResponse(todo.getId(), todo.getTitle(), todo.getDatetime(), todo.isCompleted());
    }

    // সব todos list করবে
    public List<TodoResponse> getAllTodos() {
        return todoRepository.findAll().stream()
                .map(todo -> new TodoResponse(todo.getId(), todo.getTitle(), todo.getDatetime(), todo.isCompleted()))
                .collect(Collectors.toList());
    }

    // নির্দিষ্ট todo complete করবে
    public TodoResponse completeTodo(Long id) {
        Todo todo = todoRepository.findById(id).orElseThrow();
        todo.setCompleted(true);
        todoRepository.save(todo);

        return new TodoResponse(todo.getId(), todo.getTitle(), todo.getDatetime(), todo.isCompleted());
    }
}
