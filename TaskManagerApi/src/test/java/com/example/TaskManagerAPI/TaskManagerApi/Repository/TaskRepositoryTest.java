package com.example.TaskManagerAPI.TaskManagerApi.Repository;


import com.example.TaskManagerAPI.TaskManagerApi.Entity.Task;
import com.example.TaskManagerAPI.TaskManagerApi.Enums.Priority;
import com.example.TaskManagerAPI.TaskManagerApi.Enums.TaskStatus;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
public class TaskRepositoryTest {

    @Autowired
    private TaskRepository repository;

    @Test
    void saveAndFindById() {
        Task t = new Task();
        t.setTitle("Repo Save");
        t.setDescription("Ensure repository save works");
        t.setStatus(TaskStatus.PENDING);
        t.setPriority(Priority.MEDIUM);
        t.setDueDate(LocalDate.now().plusDays(3));

        Task saved = repository.save(t);
        assertThat(saved.getId()).isNotNull();

        Task found = repository.findById(saved.getId()).orElseThrow();
        assertThat(found.getTitle()).isEqualTo("Repo Save");
    }
}

