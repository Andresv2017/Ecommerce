package com.example.demo.user.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class AddressInput {
    @Size(max=80)  private String label;
    @NotBlank @Size(max=180) private String line1;
    @Size(max=180) private String line2;
    @NotBlank @Size(max=120) private String city;
    @Size(max=120) private String region;
    @Size(max=20)  private String postalCode;
    @NotBlank @Size(max=80)  private String country;
    private Boolean isDefault = false;
}
