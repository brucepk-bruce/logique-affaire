package com.foodie.business_service.service;

import com.foodie.business_service.dto.CreateDishRequest;
import com.foodie.business_service.dto.DishDTO;
import com.foodie.business_service.model.Dish;
import com.foodie.business_service.model.Restaurant;
import com.foodie.business_service.repository.DishRepository;
import com.foodie.business_service.repository.RestaurantRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Service pour gérer les opérations sur les plats
 */
@Service
@RequiredArgsConstructor
public class DishService {

    private final DishRepository dishRepository;
    private final RestaurantRepository restaurantRepository;

    /**
     * Récupérer tous les plats
     */
    public List<DishDTO> getAllDishes() {
        return dishRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Récupérer un plat par ID
     */
    public DishDTO getDishById(Long id) {
        Dish dish = dishRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Plat non trouvé"));
        return convertToDTO(dish);
    }

    /**
     * Récupérer les plats d'un restaurant
     */
    public List<DishDTO> getDishesByRestaurantId(Long restaurantId) {
        return dishRepository.findByRestaurantId(restaurantId)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Récupérer les plats disponibles d'un restaurant
     */
    public List<DishDTO> getAvailableDishesByRestaurantId(Long restaurantId) {
        return dishRepository.findByRestaurantIdAndAvailableTrue(restaurantId)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Créer un plat
     */
    public DishDTO createDish(Long restaurantId, CreateDishRequest request, Long ownerId) {
        // Vérifier que le restaurant existe et appartient au propriétaire
        Restaurant restaurant = restaurantRepository.findById(restaurantId)
                .orElseThrow(() -> new RuntimeException("Restaurant non trouvé"));

        if (!restaurant.getOwnerId().equals(ownerId)) {
            throw new RuntimeException("Vous n'êtes pas autorisé à ajouter des plats à ce restaurant");
        }

        Dish dish = new Dish();
        dish.setName(request.getName());
        dish.setDescription(request.getDescription());
        dish.setPrice(request.getPrice());
        dish.setCategory(request.getCategory());
        dish.setImageUrl(request.getImageUrl());
        dish.setRestaurantId(restaurantId);
        dish.setAvailable(request.getAvailable());

        Dish saved = dishRepository.save(dish);
        return convertToDTO(saved);
    }

    /**
     * Mettre à jour un plat
     */
    public DishDTO updateDish(Long id, CreateDishRequest request, Long ownerId) {
        Dish dish = dishRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Plat non trouvé"));

        // Vérifier que le restaurant appartient au propriétaire
        Restaurant restaurant = restaurantRepository.findById(dish.getRestaurantId())
                .orElseThrow(() -> new RuntimeException("Restaurant non trouvé"));

        if (!restaurant.getOwnerId().equals(ownerId)) {
            throw new RuntimeException("Vous n'êtes pas autorisé à modifier ce plat");
        }

        dish.setName(request.getName());
        dish.setDescription(request.getDescription());
        dish.setPrice(request.getPrice());
        dish.setCategory(request.getCategory());
        dish.setImageUrl(request.getImageUrl());
        dish.setAvailable(request.getAvailable());

        Dish updated = dishRepository.save(dish);
        return convertToDTO(updated);
    }

    /**
     * Supprimer un plat
     */
    public void deleteDish(Long id, Long ownerId) {
        Dish dish = dishRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Plat non trouvé"));

        // Vérifier que le restaurant appartient au propriétaire
        Restaurant restaurant = restaurantRepository.findById(dish.getRestaurantId())
                .orElseThrow(() -> new RuntimeException("Restaurant non trouvé"));

        if (!restaurant.getOwnerId().equals(ownerId)) {
            throw new RuntimeException("Vous n'êtes pas autorisé à supprimer ce plat");
        }

        dishRepository.deleteById(id);
    }

    /**
     * Convertir Dish en DishDTO
     */
    private DishDTO convertToDTO(Dish dish) {
        return DishDTO.builder()
                .id(dish.getId())
                .name(dish.getName())
                .description(dish.getDescription())
                .price(dish.getPrice())
                .category(dish.getCategory())
                .imageUrl(dish.getImageUrl())
                .restaurantId(dish.getRestaurantId())
                .available(dish.getAvailable())
                .build();
    }
}