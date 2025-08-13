package com.example.TaskManagerAPI.TaskManagerApi.Repository;

import com.example.TaskManagerAPI.TaskManagerApi.Entity.Task;
import com.example.TaskManagerAPI.TaskManagerApi.Enums.TaskStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByStatus(TaskStatus status);
}
