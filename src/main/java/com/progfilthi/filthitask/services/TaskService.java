package com.progfilthi.filthitask.services;

import com.progfilthi.filthitask.mapper.ITaskMapper;
import com.progfilthi.filthitask.models.dto.CreateTaskDto;
import com.progfilthi.filthitask.models.dto.TaskResponseDto;
import com.progfilthi.filthitask.models.entities.Task;
import com.progfilthi.filthitask.repositories.ITaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TaskService {
    private final ITaskRepository taskRepository;
    private final ITaskMapper taskMapper;


    public TaskResponseDto createTask(CreateTaskDto dto){
        Task task = taskMapper.toTaskEntity(dto);

        Task createdTask = taskRepository.save(task);

        return taskMapper.toTaskResponseDto(createdTask);
    }

    public Page<TaskResponseDto> getAllTasks(Pageable pageable){
        return taskRepository.findAll(pageable).map(taskMapper::toTaskResponseDto);
    }

    public void updateTask(CreateTaskDto dto, Long id){
       taskMapper.updateFromDto(dto, id);
        taskMapper.toTaskResponseDto(taskRepository.save(taskMapper.toTaskEntity(dto)));
    }

    public void deleteTask(Long id){
        taskRepository.deleteById(id);
    }
}
