package com.foodie.business_service.service;

import com.foodie.business_service.dto.CreateRestaurantRequest;
import com.foodie.business_service.dto.RestaurantDTO;
import com.foodie.business_service.model.Restaurant;
import com.foodie.business_service.repository.RestaurantRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Service pour gérer les opérations sur les restaurants
 */
@Service
@RequiredArgsConstructor
public class RestaurantService {

    private final RestaurantRepository restaurantRepository;

    /**
     * Récupérer tous les restaurants
     */
    public List<RestaurantDTO> getAllRestaurants() {
        return restaurantRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Récupérer un restaurant par ID
     */
    public RestaurantDTO getRestaurantById(Long id) {
        Restaurant restaurant = restaurantRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Restaurant non trouvé"));
        return convertToDTO(restaurant);
    }

    /**
     * Récupérer les restaurants d'un propriétaire
     */
    public List<RestaurantDTO> getRestaurantsByOwnerId(Long ownerId) {
        return restaurantRepository.findByOwnerId(ownerId)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Récupérer les restaurants par cuisine
     */
    public List<RestaurantDTO> getRestaurantsByCuisine(String cuisine) {
        return restaurantRepository.findByCuisine(cuisine)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Créer un restaurant
     */
    public RestaurantDTO createRestaurant(CreateRestaurantRequest request, Long ownerId) {
        Restaurant restaurant = new Restaurant();
        restaurant.setName(request.getName());
        restaurant.setAddress(request.getAddress());
        restaurant.setCuisine(request.getCuisine());
        restaurant.setCategory(request.getCategory());
        restaurant.setImageUrl(request.getImageUrl());
        restaurant.setMinimumOrder(request.getMinimumOrder());
        restaurant.setOwnerId(ownerId);
        restaurant.setRating(BigDecimal.ZERO);  // ✅ CHANGÉ : 0.0 → BigDecimal.ZERO

        Restaurant saved = restaurantRepository.save(restaurant);
        return convertToDTO(saved);
    }

    /**
     * Mettre à jour un restaurant
     */
    public RestaurantDTO updateRestaurant(Long id, CreateRestaurantRequest request, Long ownerId) {
        Restaurant restaurant = restaurantRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Restaurant non trouvé"));

        // Vérifier que c'est bien le propriétaire
        if (!restaurant.getOwnerId().equals(ownerId)) {
            throw new RuntimeException("Vous n'êtes pas autorisé à modifier ce restaurant");
        }

        restaurant.setName(request.getName());
        restaurant.setAddress(request.getAddress());
        restaurant.setCuisine(request.getCuisine());
        restaurant.setCategory(request.getCategory());
        restaurant.setImageUrl(request.getImageUrl());
        restaurant.setMinimumOrder(request.getMinimumOrder());

        Restaurant updated = restaurantRepository.save(restaurant);
        return convertToDTO(updated);
    }

    /**
     * Supprimer un restaurant
     */
    public void deleteRestaurant(Long id, Long ownerId) {
        Restaurant restaurant = restaurantRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Restaurant non trouvé"));

        // Vérifier que c'est bien le propriétaire
        if (!restaurant.getOwnerId().equals(ownerId)) {
            throw new RuntimeException("Vous n'êtes pas autorisé à supprimer ce restaurant");
        }

        restaurantRepository.deleteById(id);
    }

    /**
     * Convertir Restaurant en RestaurantDTO
     */
    private RestaurantDTO convertToDTO(Restaurant restaurant) {
        return RestaurantDTO.builder()
                .id(restaurant.getId())
                .name(restaurant.getName())
                .address(restaurant.getAddress())
                .cuisine(restaurant.getCuisine())
                .category(restaurant.getCategory())
                .imageUrl(restaurant.getImageUrl())
                .rating(restaurant.getRating())
                .minimumOrder(restaurant.getMinimumOrder())
                .ownerId(restaurant.getOwnerId())
                .createdAt(restaurant.getCreatedAt())
                .build();
    }
}