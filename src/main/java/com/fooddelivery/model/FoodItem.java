package com.fooddelivery.model;

import jakarta.persistence.*;

@Entity
@Table(name = "food_items")
public class FoodItem {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long foodId;
    
    @Column(name = "food_name")
    private String foodName;
    
    @Column(name = "food_image")
    private String foodImage;
    
    @Column(name = "food_price")
    private Double foodPrice;
    
    @Column(name = "food_desc")
    private String foodDesc;
    
    @Column(name = "food_category")
    private String foodCategory;

    // Constructors
    public FoodItem() {}

    public FoodItem(Long foodId, String foodName, String foodImage, Double foodPrice, String foodDesc, String foodCategory) {
        this.foodId = foodId;
        this.foodName = foodName;
        this.foodImage = foodImage;
        this.foodPrice = foodPrice;
        this.foodDesc = foodDesc;
        this.foodCategory = foodCategory;
    }

    // Getters and Setters
    public Long getFoodId() { return foodId; }
    public void setFoodId(Long foodId) { this.foodId = foodId; }
    
    public String getFoodName() { return foodName; }
    public void setFoodName(String foodName) { this.foodName = foodName; }
    
    public String getFoodImage() { return foodImage; }
    public void setFoodImage(String foodImage) { this.foodImage = foodImage; }
    
    public Double getFoodPrice() { return foodPrice; }
    public void setFoodPrice(Double foodPrice) { this.foodPrice = foodPrice; }
    
    public String getFoodDesc() { return foodDesc; }
    public void setFoodDesc(String foodDesc) { this.foodDesc = foodDesc; }
    
    public String getFoodCategory() { return foodCategory; }
    public void setFoodCategory(String foodCategory) { this.foodCategory = foodCategory; }
}