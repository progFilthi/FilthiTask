package com.progfilthi.filthitask.services;

import com.progfilthi.filthitask.globalExceptionHandler.ResourceConflict;
import com.progfilthi.filthitask.globalExceptionHandler.ResourceNotFound;
import com.progfilthi.filthitask.mapper.ITaskMapper;
import com.progfilthi.filthitask.models.dto.CreateTaskDto;
import com.progfilthi.filthitask.models.dto.TaskResponseDto;
import com.progfilthi.filthitask.models.entities.Task;
import com.progfilthi.filthitask.repositories.ITaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class TaskService {
    private final ITaskRepository taskRepository;
    private final ITaskMapper taskMapper;


    @Transactional
    public TaskResponseDto createTask(CreateTaskDto dto){

        if(taskRepository.existsByTitle((dto.title()))){
            throw new ResourceConflict("Task with " + dto.title() + " already exists");
        }


        Task task = taskMapper.toTaskEntity(dto);

        Task createdTask = taskRepository.save(task);

        return taskMapper.toTaskResponseDto(createdTask);
    }

    @Transactional(readOnly = true)
    public Page<TaskResponseDto> getAllTasks(Pageable pageable){
        return taskRepository.findAll(pageable).map(taskMapper::toTaskResponseDto);
    }

    @Transactional(readOnly = true)
    public TaskResponseDto getTaskById(Long id){
        Task task = taskRepository.findById(id).orElseThrow(
                ()-> new ResourceNotFound("Task with id " + id + " not found")
        );

        return taskMapper.toTaskResponseDto(task);
    }

    @Transactional
    public TaskResponseDto updateTask(CreateTaskDto dto, Long id){
        Task task = taskRepository.findById(id).orElseThrow(
                ()->  new ResourceNotFound("Task with id " + id + " not found")
        );

        taskMapper.updateFromDto(dto, task);

        Task updatedTask = taskRepository.save(task);

        return taskMapper.toTaskResponseDto(updatedTask);
    }

    @Transactional
    public void deleteTask(Long id){
        if(!taskRepository.existsById(id)){
            throw new ResourceNotFound("Task with id " + id + " not found");
        }
        taskRepository.deleteById(id);
    }
}
