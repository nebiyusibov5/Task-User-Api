package com.example.demo.service;


import com.example.demo.dto.request.AssignRoleRequestDto;
import com.example.demo.dto.request.ChangeRoleRequestDto;
import com.example.demo.entity.RoleEntity;
import com.example.demo.entity.UserEntity;
import com.example.demo.entity.UserRoleEntity;
import com.example.demo.exception.UserRoleAlreadyExistsException;
import com.example.demo.exception.UserRoleNotFoundException;
import com.example.demo.repository.UserRoleRepository;
import org.springframework.stereotype.Service;

import javax.management.relation.RoleNotFoundException;

@Service
public class UserRoleService {
    private final UserRoleRepository repository;
    private final UserService userService;
    private final RoleServices roleService;

    public UserRoleService(UserRoleRepository repository, UserService userService, RoleServices roleService) {
        this.repository = repository;
        this.userService = userService;
        this.roleService = roleService;
    }

    public void addRole(AssignRoleRequestDto requestDto) throws RoleNotFoundException {
        RoleEntity roleEntity = roleService.getRoleEntityById(requestDto.getRoleId());
        UserEntity userEntity = userService.getUserEntityById(requestDto.getUserId());

        if (repository.existsByUser_IdAndRole_Id(userEntity.getId(), roleEntity.getId())) {
            throw new UserRoleAlreadyExistsException("User already has this role");
        }

        UserRoleEntity entity = new UserRoleEntity();
        entity.setUser(userEntity);
        entity.setRole(roleEntity);
        repository.save(entity);
    }

    public void changeRole(Integer id, ChangeRoleRequestDto requestDto) throws RoleNotFoundException {
        UserRoleEntity entity = repository.findById(id)
                .orElseThrow(() -> new UserRoleNotFoundException("User role not found"));

        RoleEntity roleEntity = roleService.getRoleEntityById(requestDto.getRoleId());

        if (repository.existsByUser_IdAndRole_Id(entity.getUser().getId(), roleEntity.getId())) {
            throw new UserRoleAlreadyExistsException("User already has this role");
        }

        entity.setRole(roleEntity);
        repository.save(entity);
    }

    public void deleteRole(Integer id) {
        UserRoleEntity entity = repository.findById(id)
                .orElseThrow(() -> new UserRoleNotFoundException("User role not found"));

        repository.delete(entity);
    }
}
