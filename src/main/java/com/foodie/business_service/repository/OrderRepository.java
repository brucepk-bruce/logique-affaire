package com.foodie.business_service.repository;

import com.foodie.business_service.model.Order;
import com.foodie.business_service.model.OrderStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

/**
 * Repository pour gérer les opérations en base de données sur Order
 */
@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    // Trouver toutes les commandes d'un client
    List<Order> findByCustomerId(Long customerId);

    // Trouver toutes les commandes d'un restaurant
    List<Order> findByRestaurantId(Long restaurantId);

    // Trouver toutes les commandes par statut
    List<Order> findByStatus(String status);

    // Trouver les commandes d'un client par statut
    List<Order> findByCustomerIdAndStatus(Long customerId, OrderStatus status);

    // Trouver les commandes d'un restaurant par statut
    List<Order> findByRestaurantIdAndStatus(Long restaurantId, OrderStatus status);
}