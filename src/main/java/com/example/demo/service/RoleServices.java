package com.example.demo.service;


import com.example.demo.dto.response.RoleResponseDto;
import com.example.demo.dto.request.CreateRoleRequestDto;
import com.example.demo.entity.RoleEntity;
import com.example.demo.exception.RoleAlreadyExistsException;
import com.example.demo.repository.RoleRepository;
import org.springframework.stereotype.Service;

import javax.management.relation.RoleNotFoundException;
import java.util.List;

@Service
public class RoleServices {
    private final RoleRepository roleRepository;

    public RoleServices(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    public void save(CreateRoleRequestDto requestDto) {
        String name = requestDto.getRoleName().trim().toUpperCase();
        if (!name.startsWith("ROLE_")) {
            name = "ROLE_" + name;
        }

        if (roleRepository.existsByAuthority(name)) {
            throw new RoleAlreadyExistsException("Role already exists");
        }

        RoleEntity entity = new RoleEntity();
        entity.setAuthority(name);
        roleRepository.save(entity);
    }

    public List<RoleResponseDto> getAll() {
        return roleRepository.findAll().stream()
                .map(entity -> new RoleResponseDto(entity.getId(), entity.getAuthority()))
                .toList();
    }

    protected RoleEntity getRoleEntityById(Integer id) throws RoleNotFoundException {
        return roleRepository.findById(id)
                .orElseThrow(() -> new RoleNotFoundException("Role not found"));
    }
}
