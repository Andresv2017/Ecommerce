package com.example.demo.user.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class UserCreateDTO {
    @NotBlank @Size(max=120) private String firstName;
    @NotBlank @Size(max=120) private String lastName;
    @Email @NotBlank @Size(max=160) private String email;
    @Size(max=32) private String phone;
    @NotBlank @Size(min=6, max=100) private String password; // texto plano (se encripta)
    private Boolean enabled = true;
}
