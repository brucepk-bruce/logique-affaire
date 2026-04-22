package com.foodie.business_service.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;

/**
 * Entité représentant un plat
 *
 * Table : dishes
 * Contient les informations d'un plat proposé par un restaurant
 * Chaque plat appartient à UN restaurant (relation ManyToOne)
 */
@Entity
@Table(name = "dishes")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Dish {

    /**
     * ID unique du plat (auto-incrémenté)
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Nom du plat (requis)
     * Exemple : "Burger Classique"
     */
    @Column(nullable = false)
    private String name;

    /**
     * Description détaillée du plat
     * Exemple : "Steak haché, cheddar, salade, tomate, sauce maison"
     */
    @Column(columnDefinition = "TEXT")
    private String description;

    /**
     * Prix du plat en CAD (requis)
     * Exemple : 12.50
     * ✅ CHANGÉ : Double → BigDecimal pour la précision des calculs monétaires
     */
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    /**
     * Catégorie du plat
     * Exemple : "Burgers", "Entrées", "Desserts"
     */
    private String category;

    /**
     * URL de l'image du plat
     * Exemple : URL Unsplash
     */
    @Column(name = "image_url", length = 500)
    private String imageUrl;

    /**
     * ID du restaurant auquel appartient ce plat
     * Clé étrangère vers la table restaurants
     */
    @Column(name = "restaurant_id", nullable = false)
    private Long restaurantId;

    /**
     * Indique si le plat est disponible à la commande
     * true = disponible, false = rupture de stock
     * Par défaut : true
     */
    @Column(nullable = false)
    private Boolean available = true;

    /**
     * Relation ManyToOne avec Restaurant
     * Plusieurs plats appartiennent à UN restaurant
     * fetch = LAZY : ne charge le restaurant que si on en a besoin
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "restaurant_id", insertable = false, updatable = false)
    private Restaurant restaurant;
}