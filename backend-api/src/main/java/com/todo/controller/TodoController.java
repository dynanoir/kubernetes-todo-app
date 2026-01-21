package com.todo.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import org.springframework.beans.factory.annotation.Value;
import java.util.*;

@RestController
@RequestMapping("/api")
public class TodoController {
    
    @Value("${user.service.url:http://user-service:8081}")
    private String userServiceUrl;

    private List<Map<String, String>> todos = new ArrayList<>();
    
    @GetMapping("/health")
    public Map<String, String> health() {
        Map<String, String> response = new HashMap<>();
        response.put("status", "UP");
        response.put("service", "todo-backend");
        return response;
    }
    
    @GetMapping("/todos")
    public List<Map<String, String>> getTodos() {
        return todos;
    }
    
    @PostMapping("/todos")
    public Map<String, String> createTodo(@RequestBody Map<String, String> todo) {
        todo.put("id", UUID.randomUUID().toString());
        todos.add(todo);
        return todo;
    }
    
    @GetMapping("/user")
    public String getUserInfo(@RequestParam String username) {
        RestTemplate restTemplate = new RestTemplate();
        try {
            return restTemplate.getForObject(userServiceUrl + "/user?name=" + username, String.class);
        } catch (Exception e) {
            return "User service unavailable";
        }
    }
}