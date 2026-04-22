package com.foodie.business_service.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * DTO pour créer un restaurant
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateRestaurantRequest {

    @NotBlank(message = "Le nom est requis")
    private String name;

    private String address;

    private String cuisine;

    private String category;

    private String imageUrl;

    @NotNull(message = "La commande minimum est requise")
    private BigDecimal minimumOrder;
}