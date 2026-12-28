package com.example.demo.controller;

import com.example.demo.dto.request.AddTaskRequestDto;
import com.example.demo.dto.request.UpdateTaskRequestDto;
import com.example.demo.dto.response.AllTaskResponseDto;
import com.example.demo.dto.response.PageResponseDto;
import com.example.demo.dto.response.TaskResponseDto;
import com.example.demo.entity.TaskPriority;
import com.example.demo.entity.TaskStatus;
import com.example.demo.entity.UserEntity;
import com.example.demo.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskManagmentApplication {

    private final TaskService service;

    public TaskManagmentApplication(TaskService taskService) {
        this.service = taskService;
    }

    @GetMapping
    @PreAuthorize("hasRole('ROLE_USER')")
    public PageResponseDto<AllTaskResponseDto> getAll(
            @RequestParam(defaultValue = "0") int pageNumber,
            @RequestParam(defaultValue = "10") int pageSize,
            @RequestParam(required = false) TaskStatus taskStatus,
            @RequestParam(required = false) TaskPriority taskPriority
    ) {
        return service.getAll(pageNumber, pageSize, taskStatus, taskPriority);
    }

    @GetMapping("/{id}")
    public TaskResponseDto getById(@PathVariable Integer id) {
        return service.getById(id);
    }

    ;

    @PostMapping
    public void saveTask(@RequestBody @Valid AddTaskRequestDto dto,
                         @AuthenticationPrincipal UserEntity user) {
        service.saveTask(dto, user);
    }

    @PutMapping("/{id}")
    public void update(@PathVariable Integer id, @RequestBody @Valid UpdateTaskRequestDto dto,
                       @AuthenticationPrincipal UserEntity user) {
        service.update(id, dto, user);
    }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Integer id, @AuthenticationPrincipal UserEntity user) {
        service.deleteById(id, user);
    }
}
