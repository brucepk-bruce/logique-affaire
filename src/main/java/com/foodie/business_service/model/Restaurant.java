package com.foodie.business_service.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Entité représentant un restaurant
 *
 * Table : restaurants
 * Contient les informations d'un restaurant
 * Un restaurant appartient à un restaurateur (via ownerId)
 * Un restaurant peut avoir plusieurs plats (relation OneToMany)
 */
@Entity
@Table(name = "restaurants")
@Data  // Lombok génère getters, setters, toString, equals, hashCode
@NoArgsConstructor  // Lombok génère un constructeur vide
@AllArgsConstructor  // Lombok génère un constructeur avec tous les champs
public class Restaurant {

    /**
     * ID unique du restaurant (auto-incrémenté)
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Nom du restaurant (requis)
     * Exemple : "Le Burger Gourmet"
     */
    @Column(nullable = false)
    private String name;

    /**
     * Adresse complète du restaurant
     * Exemple : "1234 Rue Laviolette, Trois-Rivières, QC"
     */
    private String address;

    /**
     * Type de cuisine du restaurant
     * Exemple : "Burgers", "Pizza", "Japonais"
     */
    private String cuisine;

    /**
     * Catégorie du restaurant (optionnel)
     * Exemple : "Fast-food", "Gastronomique"
     */
    private String category;

    /**
     * Description du restaurant
     */
    @Column(columnDefinition = "TEXT")
    private String description;

    /**
     * URL de l'image du restaurant
     * Exemple : URL Unsplash
     */
    @Column(name = "image_url", length = 500)
    private String imageUrl;

    /**
     * Temps de livraison estimé
     * Exemple : "30-45 min"
     */
    @Column(name = "delivery_time", length = 50)
    private String deliveryTime;

    /**
     * Note moyenne du restaurant (sur 5)
     * Exemple : 4.5
     * Par défaut : 0
     * ✅ CHANGÉ : Double → BigDecimal
     */
    @Column(precision = 3, scale = 2)
    private BigDecimal rating = BigDecimal.ZERO;

    /**
     * Montant minimum de commande (en CAD)
     * Exemple : 15.00
     * ✅ CHANGÉ : Double → BigDecimal
     */
    @Column(name = "minimum_order", precision = 10, scale = 2)
    private BigDecimal minimumOrder;

    /**
     * ID du propriétaire (restaurateur) du restaurant
     * Référence vers la table users du service Auth
     * IMPORTANT : On ne fait PAS de @ManyToOne car c'est dans une autre BD
     */
    @Column(name = "owner_id", nullable = false)
    private Long ownerId;

    /**
     * Date de création du restaurant
     * Remplie automatiquement à la création
     */
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    /**
     * Date de dernière mise à jour
     */
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    /**
     * Méthode appelée automatiquement AVANT l'insertion en base
     * Initialise createdAt et updatedAt
     */
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    /**
     * Méthode appelée automatiquement AVANT la mise à jour en base
     * Met à jour updatedAt
     */
    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}