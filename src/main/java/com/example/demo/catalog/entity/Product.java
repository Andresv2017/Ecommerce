package com.example.demo.catalog.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "products",
       indexes = { @Index(name = "idx_products_category", columnList = "category_id") })
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id", foreignKey = @ForeignKey(name = "fk_products_category"))
    private Category category;

    @NotBlank @Size(max = 180)
    @Column(nullable = false, length = 180)
    private String name;

    @NotBlank @Size(max = 200)
    @Column(nullable = false, length = 200, unique = true)
    private String slug;

    @Size(max = 80)
    @Column(length = 80, unique = true)
    private String sku;

    @Size(max = 120)
    @Column(length = 120)
    private String brand;

    @Size(max = 300)
    @Column(name = "short_description", length = 300)
    private String shortDescription;

    @Lob
    @Column(name = "long_description")
    private String longDescription;

    @NotNull @PositiveOrZero
    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal price;

    @NotNull @PositiveOrZero
    @Column(nullable = false)
    private Integer stock = 0;

    @NotNull
    @Column(nullable = false)
    private Boolean active = true;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;
}
