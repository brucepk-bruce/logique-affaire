package com.foodie.business_service.repository;

import com.foodie.business_service.model.Dish;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

/**
 * Repository pour gérer les opérations en base de données sur Dish
 */
@Repository
public interface DishRepository extends JpaRepository<Dish, Long> {

    // Trouver tous les plats d'un restaurant
    List<Dish> findByRestaurantId(Long restaurantId);

    // Trouver tous les plats disponibles d'un restaurant
    List<Dish> findByRestaurantIdAndAvailableTrue(Long restaurantId);

    // Trouver tous les plats par catégorie
    List<Dish> findByCategory(String category);
}