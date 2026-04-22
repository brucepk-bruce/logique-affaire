package com.foodie.business_service.repository;

import com.foodie.business_service.model.Restaurant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

/**
 * Repository pour gérer les opérations en base de données sur Restaurant
 */
@Repository
public interface RestaurantRepository extends JpaRepository<Restaurant, Long> {

    // Trouver tous les restaurants d'un propriétaire
    List<Restaurant> findByOwnerId(Long ownerId);

    // Trouver tous les restaurants par type de cuisine
    List<Restaurant> findByCuisine(String cuisine);

    // Trouver tous les restaurants par catégorie
    List<Restaurant> findByCategory(String category);
}