package com.example.demo.dto.request;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class AddUserRequestDto {
    @NotBlank @Size(min = 3, max = 30)
    String username;
    @NotBlank @Size(min = 8, max = 72)
    String password;
    @NotBlank @Email
    String email;
    String firstName;
    String lastName;
}
