package com.example.demo.dto.request;

import com.example.demo.entity.TaskPriority;
import jakarta.validation.constraints.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@Getter
@Setter
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class AddTaskRequestDto {
    @NotNull(message = "Title can not be null")
    String title;
    @NotEmpty(message = "Description can not be empty")
    String description;
    @NotNull(message = "Priority can not be null")
    TaskPriority taskPriority;
    @Min(1) @Max(100)
    Short taskWeight;
    Integer assigneeId;
    @NotNull
    Integer createdById;
}
