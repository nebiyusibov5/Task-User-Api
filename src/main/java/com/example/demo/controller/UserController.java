package com.example.demo.controller;

import com.example.demo.dto.request.AddUserRequestDto;
import com.example.demo.dto.request.ChangePasswordRequestDto;
import com.example.demo.dto.request.UpdateUserRequestDto;
import com.example.demo.dto.response.AllUserResponseDto;
import com.example.demo.dto.response.PageResponseDto;
import com.example.demo.dto.response.UserResponseDto;
import com.example.demo.service.UserService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/users")
@AllArgsConstructor
public class UserController {

    private  final UserService service;

    @GetMapping
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public PageResponseDto<AllUserResponseDto> getAll(
            @RequestParam(defaultValue = "0") int pageNumber,
            @RequestParam(defaultValue = "10") int pageSize
    ){
        return service.getAll(pageNumber,pageSize);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN') or #id == principal.id")
    public UserResponseDto getById(@PathVariable Integer id){
        return service.getById(id);

    }
    @PostMapping
    public void saveUser(@RequestBody @Valid AddUserRequestDto requestDto) {
        service.saveUser(requestDto);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public void deleteUser(@PathVariable Integer id){
        service.deleteUser(id);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN') or #id == principal.id")
    public void updateUser(@PathVariable Integer id,@RequestBody @Valid UpdateUserRequestDto requestDto){
        service.updateUser(id,requestDto);
    }

    @PatchMapping("/activate/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public void activateUser(@PathVariable Integer id){
        service.activateUser(id);
    }

    @PatchMapping("/{id}/password")
    @PreAuthorize("#id == principal.id")
    public void changePassword(@PathVariable Integer id, @RequestBody @Valid ChangePasswordRequestDto requestDto){
        service.changePassword(id, requestDto);
    }
}



