package com.foodie.business_service.model;

/**
 * Énumération des statuts possibles d'une commande
 *
 * PENDING    : Commande reçue, en attente de préparation
 * PREPARING  : Restaurant en train de préparer la commande
 * DELIVERING : Commande en cours de livraison (simulation)
 * DELIVERED  : Commande livrée au client
 * CANCELLED  : Commande annulée par le client ou le restaurant
 */
public enum OrderStatus {
    PENDING,      // En attente
    PREPARING,    // En préparation
    DELIVERING,   // En livraison
    DELIVERED,    // Livrée
    CANCELLED     // Annulée
}