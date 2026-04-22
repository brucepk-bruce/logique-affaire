package com.foodie.business_service.controller;

import com.foodie.business_service.dto.CreateRestaurantRequest;
import com.foodie.business_service.dto.RestaurantDTO;
import com.foodie.business_service.service.RestaurantService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controller pour gérer les restaurants
 */
@RestController
@RequestMapping("/api/restaurants")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class RestaurantController {

    private final RestaurantService restaurantService;

    /**
     * GET /api/restaurants - Récupérer tous les restaurants
     */
    @GetMapping
    public ResponseEntity<List<RestaurantDTO>> getAllRestaurants() {
        List<RestaurantDTO> restaurants = restaurantService.getAllRestaurants();
        return ResponseEntity.ok(restaurants);
    }

    /**
     * GET /api/restaurants/{id} - Récupérer un restaurant par ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<RestaurantDTO> getRestaurantById(@PathVariable Long id) {
        RestaurantDTO restaurant = restaurantService.getRestaurantById(id);
        return ResponseEntity.ok(restaurant);
    }

    /**
     * GET /api/restaurants/owner/{ownerId} - Récupérer les restaurants d'un propriétaire
     */
    @GetMapping("/owner/{ownerId}")
    public ResponseEntity<List<RestaurantDTO>> getRestaurantsByOwnerId(@PathVariable Long ownerId) {
        List<RestaurantDTO> restaurants = restaurantService.getRestaurantsByOwnerId(ownerId);
        return ResponseEntity.ok(restaurants);
    }

    /**
     * GET /api/restaurants/cuisine/{cuisine} - Récupérer les restaurants par cuisine
     */
    @GetMapping("/cuisine/{cuisine}")
    public ResponseEntity<List<RestaurantDTO>> getRestaurantsByCuisine(@PathVariable String cuisine) {
        List<RestaurantDTO> restaurants = restaurantService.getRestaurantsByCuisine(cuisine);
        return ResponseEntity.ok(restaurants);
    }

    /**
     * POST /api/restaurants - Créer un restaurant
     * Nécessite le token JWT pour extraire l'ownerId
     */
    @PostMapping
    public ResponseEntity<RestaurantDTO> createRestaurant(
            @Valid @RequestBody CreateRestaurantRequest request,
            @RequestHeader(value = "X-User-Id") Long userId) {  // ← ENLEVER required = false

        // Log pour debug
        System.out.println("🔍 Creating restaurant");
        System.out.println("   X-User-Id header: " + userId);
        System.out.println("   Restaurant name: " + request.getName());

        // Si userId est null, retourner une erreur
        if (userId == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
        }

        RestaurantDTO restaurant = restaurantService.createRestaurant(request, userId);

        System.out.println("✅ Restaurant created");
        System.out.println("   ID: " + restaurant.getId());
        System.out.println("   Owner ID: " + restaurant.getOwnerId());

        return ResponseEntity.status(HttpStatus.CREATED).body(restaurant);
    }

    /**
     * PUT /api/restaurants/{id} - Mettre à jour un restaurant
     */
    @PutMapping("/{id}")
    public ResponseEntity<RestaurantDTO> updateRestaurant(
            @PathVariable Long id,
            @Valid @RequestBody CreateRestaurantRequest request,
            @RequestHeader(value = "X-User-Id", required = false) Long userId) {

        if (userId == null) {
            userId = 1L;
        }

        RestaurantDTO restaurant = restaurantService.updateRestaurant(id, request, userId);
        return ResponseEntity.ok(restaurant);
    }

    /**
     * DELETE /api/restaurants/{id} - Supprimer un restaurant
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRestaurant(
            @PathVariable Long id,
            @RequestHeader(value = "X-User-Id", required = false) Long userId) {

        if (userId == null) {
            userId = 1L;
        }

        restaurantService.deleteRestaurant(id, userId);
        return ResponseEntity.noContent().build();
    }
}