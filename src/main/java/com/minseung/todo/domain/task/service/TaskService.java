package com.minseung.todo.domain.task.service;

import com.minseung.todo.domain.task.service.dto.CreateTaskCommand;
import com.minseung.todo.domain.task.service.dto.UpdateTaskCommand;

public interface TaskService {
    Long createTask(Long userId, CreateTaskCommand cmd);
    void updateTask(Long userId, Long taskId, UpdateTaskCommand cmd);
    void completeTask(Long userId, Long taskId);
    void deleteTask(Long userId, Long taskId);
}

