package com.foodie.business_service.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;

/**
 * Entité représentant un item dans une commande
 * Exemple : 2x Burger Classique à 12.50$ chacun
 */
@Entity
@Table(name = "order_items")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // ID de la commande
    @Column(name = "order_id", nullable = false)
    private Long orderId;

    // ID du plat commandé
    @Column(name = "dish_id", nullable = false)
    private Long dishId;

    // Quantité commandée
    @Column(nullable = false)
    private Integer quantity;

    // Prix unitaire au moment de la commande (peut changer dans le temps)
    @Column(name = "price", nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    // Relation avec Order
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id", insertable = false, updatable = false)
    private Order order;

    // Relation avec Dish
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "dish_id", insertable = false, updatable = false)
    private Dish dish;
}