package com.progfilthi.filthitask.mapper;

import com.progfilthi.filthitask.models.dto.CreateTaskDto;
import com.progfilthi.filthitask.models.dto.TaskResponseDto;
import com.progfilthi.filthitask.models.entities.Task;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface ITaskMapper {

    //POST
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    Task toTaskEntity(CreateTaskDto dto);

    //GET, LIST
    TaskResponseDto toTaskResponseDto(Task task);


    //PUT
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    void updateFromDto(CreateTaskDto dto, @MappingTarget Long task);

}
