package com.example.demo.user.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import java.time.LocalDateTime;

@Entity @Table(name = "addresses")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Address {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false,
            foreignKey = @ForeignKey(name = "fk_addresses_user"))
    private User user;

    @Size(max = 80) @Column(length = 80)
    private String label; // "Home", "Work"

    @NotBlank @Size(max = 180) @Column(name = "line1", nullable = false, length = 180)
    private String line1;

    @Size(max = 180) @Column(name = "line2", length = 180)
    private String line2;

    @NotBlank @Size(max = 120) @Column(nullable = false, length = 120)
    private String city;

    @Size(max = 120) @Column(length = 120)
    private String region;

    @Size(max = 20) @Column(name = "postal_code", length = 20)
    private String postalCode;

    @NotBlank @Size(max = 80) @Column(nullable = false, length = 80)
    private String country = "Peru";

    @NotNull @Column(name = "is_default", nullable = false)
    private Boolean isDefault = false;

    @CreationTimestamp @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;
}
