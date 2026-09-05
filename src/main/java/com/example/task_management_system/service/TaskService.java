package com.example.task_management_system.service;

import com.example.task_management_system.entity.TaskEntity;
import com.example.task_management_system.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository=taskRepository;
    }

    public List<TaskEntity> getAllTasks() {
        return taskRepository.findAll();
    }

    public TaskEntity createTask(TaskEntity taskEntity) {
        return taskRepository.save(taskEntity);
    }

    public TaskEntity updateTask(Long id, TaskEntity updatedTask) {
        return taskRepository.findById(id).map(taskEntity-> {
            taskEntity.setTitle(updatedTask.getTitle());
            taskEntity.setDescription(updatedTask.getDescription());
            return taskRepository.save(taskEntity);
        }).orElseThrow(()->new RuntimeException("Task not found with id: "+id));
    }

    public void deleteTask(Long id) {
        taskRepository.deleteById(id);
    }
}
