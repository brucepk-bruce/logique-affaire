package com.foodie.business_service.controller;

import com.foodie.business_service.dto.CreateOrderRequest;
import com.foodie.business_service.dto.OrderDTO;
import com.foodie.business_service.dto.UpdateOrderStatusRequest;
import com.foodie.business_service.model.OrderStatus;
import com.foodie.business_service.service.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * Controller pour gérer les commandes
 */
@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class OrderController {

    private final OrderService orderService;

    /**
     * GET /api/orders - Récupérer toutes les commandes (admin)
     */
    @GetMapping
    public ResponseEntity<List<OrderDTO>> getAllOrders() {
        List<OrderDTO> orders = orderService.getAllOrders();
        return ResponseEntity.ok(orders);
    }

    /**
     * GET /api/orders/{id} - Récupérer une commande par ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<OrderDTO> getOrderById(@PathVariable Long id) {
        OrderDTO order = orderService.getOrderById(id);
        return ResponseEntity.ok(order);
    }

    /**
     * GET /api/orders/customer/{customerId} - Récupérer les commandes d'un client
     */
    @GetMapping("/customer/{customerId}")
    public ResponseEntity<List<OrderDTO>> getOrdersByCustomerId(@PathVariable Long customerId) {
        List<OrderDTO> orders = orderService.getOrdersByCustomerId(customerId);
        return ResponseEntity.ok(orders);
    }

    /**
     * GET /api/orders/restaurant/{restaurantId} - Récupérer les commandes d'un restaurant
     */
    @GetMapping("/restaurant/{restaurantId}")
    public ResponseEntity<List<OrderDTO>> getOrdersByRestaurantId(@PathVariable Long restaurantId) {
        List<OrderDTO> orders = orderService.getOrdersByRestaurantId(restaurantId);
        return ResponseEntity.ok(orders);
    }

    /**
     * GET /api/orders/status/{status} - Récupérer les commandes par statut
     */
    @GetMapping("/status/{status}")
    public ResponseEntity<List<OrderDTO>> getOrdersByStatus(@PathVariable String status) {
        List<OrderDTO> orders = orderService.getOrdersByStatus(status);
        return ResponseEntity.ok(orders);
    }

    /**
     * POST /api/orders - Créer une commande
     */
    @PostMapping
    public ResponseEntity<?> createOrder(
            @Valid @RequestBody CreateOrderRequest request,
            @RequestHeader(value = "X-User-Id") Long userId) {  // ✅ ENLEVER required = false

        System.out.println("========== CREATE ORDER ==========");
        System.out.println("X-User-Id header: " + userId);
        System.out.println("Restaurant ID: " + request.getRestaurantId());
        System.out.println("Items count: " + request.getItems().size());
        System.out.println("=================================");

        // ✅ VÉRIFIER QUE userId N'EST PAS NULL
        if (userId == null) {
            System.err.println("❌ X-User-Id is null!");
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("error", "X-User-Id header is required"));
        }

        try {
            OrderDTO order = orderService.createOrder(request, userId);
            System.out.println("✅ Order created with ID: " + order.getId());
            return ResponseEntity.status(HttpStatus.CREATED).body(order);
        } catch (Exception e) {
            System.err.println("❌ Error creating order: " + e.getMessage());
            e.printStackTrace();
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("error", e.getMessage()));
        }
    }

    /**
     * PUT /api/orders/{id}/status - Mettre à jour le statut d'une commande
     */
    @PutMapping("/{id}/status")
    public ResponseEntity<OrderDTO> updateOrderStatus(
            @PathVariable Long id,
            @Valid @RequestBody UpdateOrderStatusRequest request) {

        OrderDTO order = orderService.updateOrderStatus(id, request);
        return ResponseEntity.ok(order);
    }

    /**
     * DELETE /api/orders/{id} - Annuler une commande.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<?> cancelOrder(
            @PathVariable Long id,
            @RequestHeader(value = "X-User-Id") Long userId) {  // ✅ ENLEVER required = false

        if (userId == null) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("error", "X-User-Id header is required"));
        }

        try {
            OrderDTO order = orderService.cancelOrder(id, userId);
            return ResponseEntity.ok(order);
        } catch (Exception e) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("error", e.getMessage()));
        }
    }
}