package com.foodie.business_service.controller;

import com.foodie.business_service.dto.CreateDishRequest;
import com.foodie.business_service.dto.DishDTO;
import com.foodie.business_service.service.DishService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controller pour gérer les plats
 */
@RestController
@RequestMapping("/api/dishes")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class DishController {

    private final DishService dishService;

    /**
     * GET /api/dishes - Récupérer tous les plats
     */
    @GetMapping
    public ResponseEntity<List<DishDTO>> getAllDishes() {
        List<DishDTO> dishes = dishService.getAllDishes();
        return ResponseEntity.ok(dishes);
    }

    /**
     * GET /api/dishes/{id} - Récupérer un plat par ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<DishDTO> getDishById(@PathVariable Long id) {
        DishDTO dish = dishService.getDishById(id);
        return ResponseEntity.ok(dish);
    }

    /**
     * GET /api/dishes/restaurant/{restaurantId} - Récupérer les plats d'un restaurant
     */
    @GetMapping("/restaurant/{restaurantId}")
    public ResponseEntity<List<DishDTO>> getDishesByRestaurantId(@PathVariable Long restaurantId) {
        List<DishDTO> dishes = dishService.getDishesByRestaurantId(restaurantId);
        return ResponseEntity.ok(dishes);
    }

    /**
     * GET /api/dishes/restaurant/{restaurantId}/available - Récupérer les plats disponibles
     */
    @GetMapping("/restaurant/{restaurantId}/available")
    public ResponseEntity<List<DishDTO>> getAvailableDishesByRestaurantId(@PathVariable Long restaurantId) {
        List<DishDTO> dishes = dishService.getAvailableDishesByRestaurantId(restaurantId);
        return ResponseEntity.ok(dishes);
    }

    /**
     * POST /api/restaurants/{restaurantId}/dishes - Créer un plat
     */
    @PostMapping("/restaurant/{restaurantId}")
    public ResponseEntity<DishDTO> createDish(
            @PathVariable Long restaurantId,
            @Valid @RequestBody CreateDishRequest request,
            @RequestHeader(value = "X-User-Id", required = false) Long userId) {

        if (userId == null) {
            userId = 1L;
        }

        DishDTO dish = dishService.createDish(restaurantId, request, userId);
        return ResponseEntity.status(HttpStatus.CREATED).body(dish);
    }

    /**
     * PUT /api/dishes/{id} - Mettre à jour un plat
     */
    @PutMapping("/{id}")
    public ResponseEntity<DishDTO> updateDish(
            @PathVariable Long id,
            @Valid @RequestBody CreateDishRequest request,
            @RequestHeader(value = "X-User-Id", required = false) Long userId) {

        if (userId == null) {
            userId = 1L;
        }

        DishDTO dish = dishService.updateDish(id, request, userId);
        return ResponseEntity.ok(dish);
    }

    /**
     * DELETE /api/dishes/{id} - Supprimer un plat
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDish(
            @PathVariable Long id,
            @RequestHeader(value = "X-User-Id", required = false) Long userId) {

        if (userId == null) {
            userId = 1L;
        }

        dishService.deleteDish(id, userId);
        return ResponseEntity.noContent().build();
    }
}