package com.example.demo.service;

import com.example.demo.converter.UserConverter;
import com.example.demo.dto.request.AddUserRequestDto;
import com.example.demo.dto.request.ChangePasswordRequestDto;
import com.example.demo.dto.request.UpdateUserRequestDto;
import com.example.demo.dto.response.AllUserResponseDto;
import com.example.demo.dto.response.PageResponseDto;
import com.example.demo.dto.response.UserResponseDto;
import com.example.demo.entity.RoleEntity;
import com.example.demo.entity.UserEntity;
import com.example.demo.entity.UserRoleEntity;
import com.example.demo.exception.InvalidPasswordException;
import com.example.demo.exception.UserAlreadyActivatedException;
import com.example.demo.exception.UserAlreadyExistsException;
import com.example.demo.exception.UserNotFoundException;
import com.example.demo.repository.RoleRepository;
import com.example.demo.repository.UserRepository;
import com.example.demo.repository.UserRoleRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import org.springframework.data.domain.Pageable;
import java.util.List;
@Slf4j
@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository repository;
    private  final UserConverter converter;
    private  final PasswordEncoder passwordEncoder;
    private final RoleRepository roleRepository;
    private final UserRoleRepository userRoleRepository;

    public PageResponseDto<AllUserResponseDto> getAll(
            int pageNumber,
            int pageSize
    ){
        Pageable pageable=PageRequest.of(
                pageNumber,
                pageSize,
                Sort.by(Sort.Direction.DESC,"id")
        );
        Page<UserEntity> page=repository.findAll(pageable);
        List<AllUserResponseDto> elements=page.getContent()
                .stream()
                .map(converter::toAllResponseDtoFromUserEntity)
                .toList();
        return new PageResponseDto<>(
                elements,
                page.getNumber(),
                page.getSize(),
                page.getTotalElements(),
                page.getTotalPages(),
                !page.hasNext()
        );
    }

    //select
    public UserResponseDto getById(Integer id){
        UserEntity userEntity= getUserEntityById(id);
        return converter.toUserResponseDtoFromUserEntity(userEntity);
    }
    //create
    public void saveUser(AddUserRequestDto requestDto){
        if (
                repository.existsByUsernameIgnoreCase(requestDto.getUsername())
        ){
            throw new UserAlreadyExistsException("Username already exists!");
        }
        if (repository.existsByEmailIgnoreCase(requestDto.getEmail())){
            throw new UserAlreadyExistsException("Email already exists!");
        }
        UserEntity entity=converter.toEntityFromAddUserRequestDto(requestDto);
        entity.setPassword(passwordEncoder.encode(requestDto.getPassword()));
        entity.setEnabled(true);
        repository.save(entity);

        RoleEntity role = roleRepository.findByAuthority("ROLE_USER")
                .orElseGet(() -> roleRepository.save(new RoleEntity(null, "ROLE_USER")));
        userRoleRepository.save(new UserRoleEntity(null, entity, role));
    }
    //delete
    public void deleteUser(Integer id){
       UserEntity entity=getUserEntityById(id);
        repository.delete(entity);
    }
    //update
    public void  updateUser(Integer id, UpdateUserRequestDto requestDto){
        UserEntity entity=getUserEntityById(id);
        if (repository.existsByEmailAndIdNot(requestDto.getEmail(),id)){
            throw new UserAlreadyExistsException("Email already exists!");
        }
        entity.setEmail(requestDto.getEmail());
        entity.setFirstName(requestDto.getFirstName());
        entity.setLastName(requestDto.getLastName());

        repository.save(entity);
    }

    //activate user
    public void activateUser(Integer id){
        UserEntity entity=getUserEntityById(id);
        if (entity.isEnabled()){
            throw new UserAlreadyActivatedException("User already activated!");
        }
        entity.setEnabled(true);
        repository.save(entity);
    }

    //change Password
    public void changePassword(Integer id, ChangePasswordRequestDto requestDto){
        UserEntity entity = getUserEntityById(id);
        boolean isCorrect=passwordEncoder.matches(requestDto.getOldPassword(), entity.getPassword());
        if (!isCorrect){
            throw new InvalidPasswordException("Old password is incorrect!");
        }
        if (!requestDto.getNewPassword().equals(requestDto.getConfirmPassword())) {
            throw new InvalidPasswordException("Passwords do not match!");
        }
            entity.setPassword(passwordEncoder.encode(requestDto.getNewPassword()));
            repository.save(entity);

    }

    UserEntity getUserEntityById(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> {
                    log.warn("User not found, id={}", id);
                    return new UserNotFoundException("User not found");
                });
    }


}
