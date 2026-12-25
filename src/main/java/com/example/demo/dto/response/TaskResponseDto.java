package com.example.demo.dto.response;

import com.example.demo.entity.TaskPriority;
import com.example.demo.entity.TaskStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Data
@Getter
@Setter
@AllArgsConstructor
public class TaskResponseDto {
    Integer id;
    String title;
    String description;
    TaskStatus taskStatus;
    TaskPriority taskPriority;
    Short taskWeight;
    LocalDateTime createdAt;
    Integer createdById;
    String createdByUsername;
    Integer assigneeId;
    String assigneeUsername;

}
