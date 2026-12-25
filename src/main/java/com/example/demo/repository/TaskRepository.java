package com.example.demo.repository;

import com.example.demo.entity.TaskEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TaskRepository extends JpaRepository<TaskEntity, Integer>,
        JpaSpecificationExecutor<TaskEntity> {
    boolean existsByTitleIgnoreCase(String title);
    boolean existsByTitleAndIdNot(String title, Integer id);
    Optional<TaskEntity> findByIdAndStatusTrue(int id);
}
