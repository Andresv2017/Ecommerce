package com.example.demo.user.dto;

import lombok.*;
import java.time.LocalDateTime;
import java.util.Set;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class UserResponseDTO {
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private Boolean enabled;
    private Set<String> roles; // nombres de rol
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
