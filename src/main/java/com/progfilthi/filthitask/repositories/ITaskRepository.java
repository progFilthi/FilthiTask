package com.progfilthi.filthitask.repositories;

import com.progfilthi.filthitask.models.entities.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ITaskRepository extends JpaRepository<Task, Long> {
    boolean existsByTitle(String title);
}
