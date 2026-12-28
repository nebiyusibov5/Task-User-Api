package com.example.demo.service;

import com.example.demo.converter.TaskConverter;
import com.example.demo.dto.request.AddTaskRequestDto;
import com.example.demo.dto.request.UpdateTaskRequestDto;
import com.example.demo.dto.response.AllTaskResponseDto;
import com.example.demo.dto.response.PageResponseDto;
import com.example.demo.dto.response.TaskResponseDto;
import com.example.demo.entity.TaskEntity;
import com.example.demo.entity.TaskPriority;
import com.example.demo.entity.TaskStatus;
import com.example.demo.entity.UserEntity;
import com.example.demo.exception.*;
import com.example.demo.repository.TaskRepository;
import com.example.demo.repository.UserRepository;
import com.example.demo.specification.TaskSpecification;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import org.springframework.data.domain.Pageable;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Slf4j
public class TaskService {

    private final TaskRepository repository;
    private final TaskConverter converter;
    private final UserRepository userRepository;

    public TaskService(TaskRepository repository, TaskConverter converter, UserRepository userRepository) {
        this.repository = repository;
        this.converter = converter;
        this.userRepository = userRepository;
    }

    @Transactional(readOnly = true)
    public PageResponseDto<AllTaskResponseDto> getAll(
            int pageNumber,
            int pageSize,
            TaskStatus taskStatus,
            TaskPriority taskPriority
    ) {

        Pageable pageable = PageRequest.of(
                pageNumber,
                pageSize,
                Sort.by(Sort.Direction.DESC, "id")
        );
        Specification<TaskEntity> specification = Specification.allOf(
                TaskSpecification.isActive(),
                TaskSpecification.hasTaskStatus(taskStatus),
                TaskSpecification.hasTaskPriority(taskPriority)
        );
        Page<TaskEntity> page = repository.findAll(specification, pageable);
        List<AllTaskResponseDto> elements = page.getContent()
                .stream()
                .map(converter::toAllTaskResponseDtoFromEntity)
                .toList();

        return new PageResponseDto<>(
                elements,
                page.getNumber(),
                page.getSize(),
                page.getTotalElements(),
                page.getTotalPages(),
                page.hasNext()
        );
    }

    //select
    @Transactional(readOnly = true)
    public TaskResponseDto getById(Integer id) {
        TaskEntity taskEntity = getEntityById(id);
        return converter.toTaskResponseDtoFromEntity(taskEntity);
    }

    // create
    public void saveTask(AddTaskRequestDto requestDto, UserEntity currentUser) {
        log.debug("Task saving, title={}", requestDto.getTitle());
        if (repository.existsByTitleIgnoreCase(requestDto.getTitle())) {
            log.warn("Task already exists, title={}", requestDto.getTitle());
            throw new TaskAlreadyExistsException("Task already exists!");
        }
        UserEntity assignee = null;
        if (requestDto.getAssigneeId() != null) {
            assignee = userRepository.findById(requestDto.getAssigneeId())
                    .orElseThrow(() -> new UserNotFoundException("Assignee not found!"));
        }
        TaskEntity entity = converter.toEntityFromAddTaskRequestDto(requestDto);
        entity.setCreatedBy(currentUser);
        entity.setAssignee(assignee);

        entity = repository.save(entity);
        log.info("Task created, id={}", entity.getId());
    }

    //delete
    @Transactional
    public void deleteById(Integer id, UserEntity currentUser) {
        log.debug("Task deleting, id={}", id);
        TaskEntity entity = getEntityById(id);
        if (!isOwnerOrAdmin(entity, currentUser)) {
            throw new AccessDeniedException("Access denied");
        }
        entity.setStatus(false);
        repository.save(entity);
        log.info("Task deleted, id={}", id);
    }


    //update
    @Transactional
    public void update(Integer id, UpdateTaskRequestDto requestDto, UserEntity currentUser) {
        log.debug("Task updating, id={}", id);
        TaskEntity entity = getEntityById(id);
        if (!isOwnerOrAdmin(entity, currentUser) && !isAssignee(entity, currentUser)) {
            throw new AccessDeniedException("Access denied");
        }

        if (repository.existsByTitleAndIdNot(requestDto.getTitle(), id)) {
            log.warn("Task already exists, id={}, title={}", id, requestDto.getTitle());
            throw new TaskAlreadyExistsException("Task already exists!");
        }
        if (entity.getStatus().equals(false) || entity.getTaskStatus().equals(TaskStatus.DONE)) {
            log.warn("Task modification failed, id={}, status={}, taskStatus={}",
                    id, entity.getStatus(), entity.getTaskStatus());
            throw new InvalidTaskModificationException("Invalid task modification!");
        }
        if (requestDto.getAssigneeId() != null) {
            UserEntity assignee = userRepository.findById(requestDto.getAssigneeId())
                    .orElseThrow(() -> new UserNotFoundException("Assignee not found!"));
            entity.setAssignee(assignee);
        }
        entity.setTitle(requestDto.getTitle().trim());
        entity.setDescription(requestDto.getDescription().trim());
        entity.setTaskWeight(requestDto.getTaskWeight());
        entity.setTaskStatus(requestDto.getTaskStatus());
        entity.setTaskPriority(requestDto.getTaskPriority());

        repository.save(entity);
        log.info("Task updated, id={}", id);
    }

    private boolean isOwnerOrAdmin(TaskEntity task, UserEntity user) {
        boolean admin = user.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
        return admin || (task.getCreatedBy() != null
                && task.getCreatedBy().getId().equals(user.getId()));
    }

    private boolean isAssignee(TaskEntity task, UserEntity user) {
        return task.getAssignee() != null && task.getAssignee().getId().equals(user.getId());
    }

    private TaskEntity getEntityById(Integer id) {
        return repository.findByIdAndStatusTrue(id)
                .orElseThrow(() -> {
                    log.warn("Task not found, id={}", id);
                    return new TaskNotFoundException("Task not found");
                });
    }
}