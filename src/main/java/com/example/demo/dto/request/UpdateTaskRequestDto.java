package com.example.demo.dto.request;

import com.example.demo.entity.TaskPriority;
import com.example.demo.entity.TaskStatus;
import jakarta.validation.constraints.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UpdateTaskRequestDto {
    @NotNull(message = "Title can not be null")
    String title;
    @NotEmpty(message = "Description can not be empty")
    String description;
    @NotNull(message = "Status can not be null")
    TaskStatus taskStatus;
    @NotNull(message = "Priority can not be null")
    TaskPriority taskPriority;
    @Min(1) @Max(100)
    Short taskWeight;
    Integer assigneeId;
}
