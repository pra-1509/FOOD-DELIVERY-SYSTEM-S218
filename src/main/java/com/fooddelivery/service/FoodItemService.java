package com.fooddelivery.service;

import com.fooddelivery.model.FoodItem;
import java.util.List;

public interface FoodItemService {
    List<FoodItem> getAllFoodItems();
    List<FoodItem> getFoodItemsByCategory(String category);
    FoodItem getFoodItemById(Long id);
    FoodItem saveFoodItem(FoodItem foodItem);
    void deleteFoodItem(Long id);
}