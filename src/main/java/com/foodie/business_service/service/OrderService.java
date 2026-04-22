package com.foodie.business_service.service;

import com.foodie.business_service.dto.*;
import com.foodie.business_service.model.*;
import com.foodie.business_service.repository.DishRepository;
import com.foodie.business_service.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final DishRepository dishRepository;

    public List<OrderDTO> getAllOrders() {
        return orderRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public OrderDTO getOrderById(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Commande non trouvée"));
        return convertToDTO(order);
    }

    public List<OrderDTO> getOrdersByCustomerId(Long customerId) {
        return orderRepository.findByCustomerId(customerId)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<OrderDTO> getOrdersByRestaurantId(Long restaurantId) {
        return orderRepository.findByRestaurantId(restaurantId)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    // ✅ CHANGÉ : Accepte String au lieu d'OrderStatus
    public List<OrderDTO> getOrdersByStatus(String status) {
        return orderRepository.findByStatus(status)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public OrderDTO createOrder(CreateOrderRequest request, Long customerId) {
        Order order = new Order();
        order.setCustomerId(customerId);
        order.setRestaurantId(request.getRestaurantId());

        // ✅ Utiliser l'ENUM et convertir en String
        order.setStatus(OrderStatus.PENDING.name());

        order.setDeliveryAddress(request.getDeliveryAddress());
        order.setPaymentMethod(request.getPaymentMethod());

        List<OrderItem> items = new ArrayList<>();
        BigDecimal totalAmount = BigDecimal.ZERO;

        for (CreateOrderItemRequest itemRequest : request.getItems()) {
            Dish dish = dishRepository.findById(itemRequest.getDishId())
                    .orElseThrow(() -> new RuntimeException("Plat non trouvé: " + itemRequest.getDishId()));

            if (!dish.getRestaurantId().equals(request.getRestaurantId())) {
                throw new RuntimeException("Le plat " + dish.getName() + " n'appartient pas à ce restaurant");
            }

            if (!dish.getAvailable()) {
                throw new RuntimeException("Le plat " + dish.getName() + " n'est plus disponible");
            }

            OrderItem orderItem = new OrderItem();
            orderItem.setDishId(dish.getId());
            orderItem.setQuantity(itemRequest.getQuantity());
            orderItem.setPrice(dish.getPrice());

            items.add(orderItem);

            BigDecimal itemTotal = dish.getPrice().multiply(new BigDecimal(itemRequest.getQuantity()));
            totalAmount = totalAmount.add(itemTotal);
        }

        order.setTotalAmount(totalAmount);
        Order savedOrder = orderRepository.save(order);

        for (OrderItem item : items) {
            item.setOrderId(savedOrder.getId());
        }
        savedOrder.setItems(items);

        Order finalOrder = orderRepository.save(savedOrder);
        return convertToDTO(finalOrder);
    }

    public OrderDTO updateOrderStatus(Long id, UpdateOrderStatusRequest request) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Commande non trouvée"));

        order.setStatus(request.getStatus());
        Order updated = orderRepository.save(order);
        return convertToDTO(updated);
    }

    public OrderDTO cancelOrder(Long id, Long customerId) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Commande non trouvée"));

        if (!order.getCustomerId().equals(customerId)) {
            throw new RuntimeException("Vous n'êtes pas autorisé à annuler cette commande");
        }

        // ✅ Comparaison String à String
        if (!OrderStatus.PENDING.name().equals(order.getStatus())) {
            throw new RuntimeException("Vous ne pouvez annuler que les commandes en attente");
        }

        order.setStatus(OrderStatus.CANCELLED.name());
        Order cancelled = orderRepository.save(order);
        return convertToDTO(cancelled);
    }

    private OrderDTO convertToDTO(Order order) {
        List<OrderItemDTO> itemDTOs = order.getItems().stream()
                .map(item -> {
                    String dishName = dishRepository.findById(item.getDishId())
                            .map(Dish::getName)
                            .orElse("Plat inconnu");

                    return OrderItemDTO.builder()
                            .id(item.getId())
                            .dishId(item.getDishId())
                            .dishName(dishName)
                            .quantity(item.getQuantity())
                            .price(item.getPrice())
                            .build();
                })
                .collect(Collectors.toList());

        return OrderDTO.builder()
                .id(order.getId())
                .customerId(order.getCustomerId())
                .restaurantId(order.getRestaurantId())
                .status(order.getStatus())
                .totalAmount(order.getTotalAmount())
                .deliveryAddress(order.getDeliveryAddress())
                .paymentMethod(order.getPaymentMethod())
                .items(itemDTOs)
                .createdAt(order.getCreatedAt())
                .updatedAt(order.getUpdatedAt())
                .build();
    }
}