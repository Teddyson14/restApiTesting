package org.example.restapitesting.controller;

import org.example.restapitesting.dto.TaskRequest;
import org.example.restapitesting.model.Task;
import org.example.restapitesting.service.TaskService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/tasks")
public class TaskController {
    private final TaskService taskService;
    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    // Создание задачи
    @PostMapping
    public ResponseEntity<Task> createTask(@Valid @RequestBody TaskRequest request) {
        Task task = taskService.createTask(request.getTitle(), request.getDescription(), request.getCompleted());
        return ResponseEntity.ok(task);
    }

    // Получение списка задач (+ фильтрация по статусу)
    @GetMapping
    public ResponseEntity<List<Task>> getTasks(@RequestParam(required = false) Boolean completed) {
        return ResponseEntity.ok(taskService.getTasks(completed));
    }

    // Получение конкретной задачи
    @GetMapping("/{id}")
    public ResponseEntity<Task> getTask(@PathVariable Long id) {
        Task task = taskService.getTask(id);
        if (task == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(task);
    }

    // Обновление задачи
    @PutMapping("/{id}")
    public ResponseEntity<Task> updateTask(@PathVariable Long id, @RequestBody TaskRequest request) {
        Task task = taskService.updateTask(id, request.getTitle(), request.getDescription(), request.getCompleted());
        if (task == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(task);
    }

    // Удаление задачи
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long id) {
        boolean removed = taskService.deleteTask(id);
        if (!removed) return ResponseEntity.notFound().build();
        return ResponseEntity.noContent().build();
    }
}
