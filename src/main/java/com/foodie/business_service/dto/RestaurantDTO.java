package com.foodie.business_service.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * DTO pour retourner les infos d'un restaurant
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RestaurantDTO {
    private Long id;
    private String name;
    private String address;
    private String cuisine;
    private String category;
    private String imageUrl;
    private BigDecimal rating;
    private BigDecimal minimumOrder;
    private Long ownerId;
    private LocalDateTime createdAt;
}