package com.example.demo.controller;


import com.example.demo.dto.request.AssignRoleRequestDto;
import com.example.demo.dto.request.ChangeRoleRequestDto;
import com.example.demo.service.UserRoleService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.management.relation.RoleNotFoundException;

@RestController
@RequestMapping("/api/user-roles")
public class UserRoleController {

    private final UserRoleService service;

    public UserRoleController(UserRoleService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public void addRole(@RequestBody @Valid AssignRoleRequestDto requestDto) throws RoleNotFoundException {
        service.addRole(requestDto);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public void changeRole(
            @PathVariable Integer id,
            @RequestBody @Valid ChangeRoleRequestDto requestDto) throws RoleNotFoundException {
        service.changeRole(id, requestDto);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public void deleteRole(@PathVariable Integer id) {
        service.deleteRole(id);
    }
}