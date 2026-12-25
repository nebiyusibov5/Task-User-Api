package com.example.demo.converter;

import com.example.demo.dto.request.AddTaskRequestDto;
import com.example.demo.dto.response.AllTaskResponseDto;
import com.example.demo.dto.response.TaskResponseDto;
import com.example.demo.entity.TaskEntity;
import com.example.demo.entity.TaskStatus;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class TaskConverter {

    public TaskResponseDto toTaskResponseDtoFromEntity(TaskEntity taskEntity) {
        return new TaskResponseDto(
                taskEntity.getId(),
                taskEntity.getTitle(),
                taskEntity.getDescription(),
                taskEntity.getTaskStatus(),
                taskEntity.getTaskPriority(),
                taskEntity.getTaskWeight(),
                taskEntity.getCreatedAt(),

                taskEntity.getCreatedBy() != null ? taskEntity.getCreatedBy().getId() : null,
                taskEntity.getCreatedBy() != null ? taskEntity.getCreatedBy().getUsername() : null,
                taskEntity.getAssignee() != null ? taskEntity.getAssignee().getId() : null,
                taskEntity.getAssignee() != null ? taskEntity.getAssignee().getUsername() : null
        );
    }

    public AllTaskResponseDto toAllTaskResponseDtoFromEntity(TaskEntity taskEntity) {
        return new AllTaskResponseDto(
                taskEntity.getId(),
                taskEntity.getTitle(),
                taskEntity.getTaskStatus(),

                taskEntity.getAssignee() != null ? taskEntity.getAssignee().getUsername() : null
        );
    }

    public TaskEntity toEntityFromAddTaskRequestDto(AddTaskRequestDto requestDto) {
        TaskEntity entity = new TaskEntity();
        entity.setTitle(requestDto.getTitle());
        entity.setDescription(requestDto.getDescription());
        entity.setTaskWeight(requestDto.getTaskWeight());
        entity.setTaskStatus(TaskStatus.TODO);
        entity.setTaskPriority(requestDto.getTaskPriority());
        entity.setStatus(true);
        entity.setCreatedAt(LocalDateTime.now());

        return entity;
    }

}
