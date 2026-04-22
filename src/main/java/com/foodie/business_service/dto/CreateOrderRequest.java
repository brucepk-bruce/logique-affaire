package com.foodie.business_service.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateOrderRequest {

    @NotNull(message = "L'ID du restaurant est requis")
    private Long restaurantId;

    @NotBlank(message = "L'adresse de livraison est requise")
    private String deliveryAddress;  // ✅ String simple

    @NotBlank(message = "Le mode de paiement est requis")
    private String paymentMethod;

    @NotNull(message = "Les items sont requis")
    private List<CreateOrderItemRequest> items;
}