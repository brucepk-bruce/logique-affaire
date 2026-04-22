package com.foodie.business_service.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderDTO {
    private Long id;
    private Long customerId;
    private Long restaurantId;
    private String status;  // ✅ String au lieu d'OrderStatus
    private BigDecimal totalAmount;  // ✅ Nom correct
    private String deliveryAddress;  // ✅ String simple au lieu de DeliveryAddressDTO
    private String paymentMethod;
    private List<OrderItemDTO> items;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}