package com.foodie.business_service.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * DTO pour créer un plat
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateDishRequest {

    @NotBlank(message = "Le nom est requis")
    private String name;

    private String description;

    @NotNull(message = "Le prix est requis")
    private BigDecimal price;

    private String category;

    private String imageUrl;

    private Boolean available = true;
}