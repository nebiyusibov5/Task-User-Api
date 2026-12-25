package com.example.demo.converter;

import com.example.demo.dto.request.AddUserRequestDto;
import com.example.demo.dto.response.AllUserResponseDto;
import com.example.demo.dto.response.UserResponseDto;
import com.example.demo.entity.UserEntity;
import org.springframework.stereotype.Component;


@Component
public class UserConverter {
    public UserResponseDto toUserResponseDtoFromUserEntity(UserEntity userEntity){
        return new UserResponseDto(
                userEntity.getId(),
                userEntity.getUsername(),
                userEntity.getEmail(),
                userEntity.getFirstName(),
                userEntity.getLastName()
        );
    }

    public AllUserResponseDto toAllResponseDtoFromUserEntity(UserEntity userEntity){
            return new AllUserResponseDto(
                    userEntity.getId(),
                    userEntity.getUsername(),
                    userEntity.getEmail()
            );
    }

    public UserEntity toEntityFromAddUserRequestDto(AddUserRequestDto requestDto){
            UserEntity entity=new UserEntity();
            entity.setUsername(requestDto.getUsername());
            entity.setEmail(requestDto.getEmail());
            entity.setFirstName(requestDto.getFirstName());
            entity.setLastName(requestDto.getLastName());

            return entity;
    }
}
