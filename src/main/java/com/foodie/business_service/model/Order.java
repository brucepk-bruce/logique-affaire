package com.foodie.business_service.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Entité représentant une commande
 */
@Entity
@Table(name = "orders")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // ID du client (référence vers Auth Service)
    @Column(name = "customer_id", nullable = false)
    private Long customerId;

    // ID du restaurant
    @Column(name = "restaurant_id", nullable = false)
    private Long restaurantId;

    // Adresse de livraison complète
    @Column(name = "delivery_address", nullable = false, length = 500)
    private String deliveryAddress;

    // Prix total de la commande
    @Column(name = "total_amount", nullable = false, precision = 10, scale = 2)
    private BigDecimal totalAmount;

    // Statut de la commande
    // ✅ UTILISE L'ENUM pour plus de sécurité
    // Statut de la commande
    @Column(nullable = false, length = 50)
    private String status = "PENDING";

    // Mode de paiement : "Carte crédit", "Carte débit", "Espèces"
    @Column(name = "payment_method", length = 50)
    private String paymentMethod;

    // Instructions de livraison optionnelles
    @Column(name = "delivery_instructions", columnDefinition = "TEXT")
    private String deliveryInstructions;

    // Date de création
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    // Date de dernière modification
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    // Relation avec OrderItem (une commande contient plusieurs items)
    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<OrderItem> items = new ArrayList<>();

    // Relation avec Restaurant
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "restaurant_id", insertable = false, updatable = false)
    private Restaurant restaurant;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}