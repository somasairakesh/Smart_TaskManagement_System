package com.rakesh.taskmanagement.service;

import com.rakesh.taskmanagement.dto.TaskDTO;
import com.rakesh.taskmanagement.model.TaskPriority;
import com.rakesh.taskmanagement.model.TaskStatus;

import java.util.List;

public interface TaskService {
    TaskDTO createTask(TaskDTO taskDTO);
    TaskDTO getTaskById(Long id);
    List<TaskDTO> getAllTasks();
    TaskDTO updateTask(Long id, TaskDTO taskDTO);
    void deleteTask(Long id);
    List<TaskDTO> getTasksByStatus(TaskStatus status);
    List<TaskDTO> getTasksByPriority(TaskPriority priority);
    List<TaskDTO> getTasksByAssignee(String assignedTo);
    List<TaskDTO> searchTasks(String keyword);
    TaskDTO updateTaskStatus(Long id, TaskStatus status);
}
