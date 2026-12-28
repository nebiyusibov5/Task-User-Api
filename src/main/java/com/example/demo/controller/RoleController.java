package com.example.demo.controller;


import com.example.demo.dto.request.CreateRoleRequestDto;
import com.example.demo.dto.response.RoleResponseDto;
import com.example.demo.service.RoleServices;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.awt.*;
import java.util.List;

@RestController
@RequestMapping("/api/roles")
@PreAuthorize("hasRole('ADMIN')")
public class RoleController {

    private final RoleServices roleService;

    public RoleController(RoleServices roleService) {
        this.roleService = roleService;
    }

    @PostMapping
    public void save(@RequestBody CreateRoleRequestDto requestDto) {
        roleService.save(requestDto);
    }

    @GetMapping
    public List<RoleResponseDto> getAll() {
        return roleService.getAll();
    }
}
