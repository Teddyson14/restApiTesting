package org.example.restapitesting.service;
import org.example.restapitesting.model.Task;

import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Service
public class TaskService {
    private final Map<Long, Task> tasks = new ConcurrentHashMap<>();
    private final AtomicLong counter = new AtomicLong(1);

    public Task createTask(String title, String description, Boolean completed) {
        Long id = counter.getAndIncrement();
        Task task = new Task(id, title, description, completed != null ? completed : false);
        tasks.put(id, task);
        return task;
    }

    public List<Task> getTasks(Boolean completed) {
        return tasks.values().stream()
                .filter(task -> completed == null || task.isCompleted() == completed)
                .collect(Collectors.toList());
    }

    public Task getTask(Long id) {
        return tasks.get(id);
    }

    public Task updateTask(Long id, String title, String description, Boolean completed) {
        Task task = tasks.get(id);
        if (task == null) return null;

        if (title != null) task.setTitle(title);
        if (description != null) task.setDescription(description);
        if (completed != null) task.setCompleted(completed);

        return task;
    }

    public boolean deleteTask(Long id) {
        return tasks.remove(id) != null;
    }
}
