package com.example.demo.repository;

import com.example.demo.entity.UserEntity;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.Optional;


@Repository
public interface UserRepository extends JpaRepository<UserEntity,Integer>,
        JpaSpecificationExecutor<UserEntity> {
    boolean existsByUsernameIgnoreCase(String username);
    boolean existsByEmailIgnoreCase(String email);
    boolean existsByEmailAndIdNot(String email, Integer id);

    @EntityGraph(attributePaths = {"roles","roles.role"})
    Optional<UserEntity> findByUsernameAndIsEnabledTrue(String username);

}
