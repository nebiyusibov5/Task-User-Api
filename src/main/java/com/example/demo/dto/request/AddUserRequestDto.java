package com.example.demo.dto.request;


import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class AddUserRequestDto {
    String username;
    String password;
    String email;
    String firstName;
    String lastName;
}
