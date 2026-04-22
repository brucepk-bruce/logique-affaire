package com.foodie.business_service.repository;

import com.foodie.business_service.model.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

/**
 * Repository pour gérer les opérations en base de données sur OrderItem
 */
@Repository
public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {

    // Trouver tous les items d'une commande
    List<OrderItem> findByOrderId(Long orderId);
}