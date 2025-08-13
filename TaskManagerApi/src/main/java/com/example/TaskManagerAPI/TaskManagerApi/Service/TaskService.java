package com.example.TaskManagerAPI.TaskManagerApi.Service;

import com.example.TaskManagerAPI.TaskManagerApi.Dto.TaskRequestDto;
import com.example.TaskManagerAPI.TaskManagerApi.Dto.TaskResponseDto;
import com.example.TaskManagerAPI.TaskManagerApi.Entity.Task;
import com.example.TaskManagerAPI.TaskManagerApi.Exception.TaskNotFoundException;
import com.example.TaskManagerAPI.TaskManagerApi.Repository.TaskRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class TaskService {

    private final TaskRepository repository;

    public TaskService(TaskRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public TaskResponseDto create(TaskRequestDto dto) {
        Task entity = toEntity(new Task(), dto);
        Task saved = repository.save(entity);
        return toDto(saved);
    }

    @Transactional(readOnly = true)
    public TaskResponseDto getById(Long id) {
        Task task = repository.findById(id).orElseThrow(() -> new TaskNotFoundException(id));
        return toDto(task);
    }

    @Transactional(readOnly = true)
    public List<TaskResponseDto> getAll() {
        return repository.findAll().stream().map(this::toDto).toList();
    }

    @Transactional
    public TaskResponseDto update(Long id, TaskRequestDto dto) {
        Task task = repository.findById(id).orElseThrow(() -> new TaskNotFoundException(id));
        Task updated = repository.save(toEntity(task, dto));
        return toDto(updated);
    }

    @Transactional
    public void delete(Long id) {
        Task task = repository.findById(id).orElseThrow(() -> new TaskNotFoundException(id));
        repository.delete(task);
    }

    private Task toEntity(Task task, TaskRequestDto dto) {
        task.setTitle(dto.getTitle());
        task.setDescription(dto.getDescription());
        task.setStatus(dto.getStatus());
        task.setPriority(dto.getPriority());
        task.setDueDate(dto.getDueDate());
        return task;
    }

    private TaskResponseDto toDto(Task task) {
        TaskResponseDto dto = new TaskResponseDto();
        dto.setId(task.getId());
        dto.setTitle(task.getTitle());
        dto.setDescription(task.getDescription());
        dto.setStatus(task.getStatus());
        dto.setPriority(task.getPriority());
        dto.setDueDate(task.getDueDate());
        dto.setCreatedAt(task.getCreatedAt());
        dto.setUpdatedAt(task.getUpdatedAt());
        return dto;
    }
}

