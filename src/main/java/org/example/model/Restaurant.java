package org.example.model;

import java.util.List;

public class Restaurant {
    String name;


    @Override
    public String toString() {
        return "Restaurant{" +
                "totalRatings=" + totalRatings +
                ", avgRating=" + avgRating +
                ", foodItemPrice=" + foodItemPrice +
                ", foodItemName='" + foodItemName + '\'' +
                ", serviceablePinCodes=" + serviceablePinCodes +
                ", name='" + name + '\'' +
                '}';
    }

    List<Integer> serviceablePinCodes;

    String foodItemName;

    Integer foodItemPrice;

    Double avgRating;

    Integer totalRatings;

    public Double getAvgRating() {
        return avgRating;
    }

    public void setAvgRating(Double avgRating) {
        this.avgRating = avgRating;
    }

    public Integer getTotalRatings() {
        return totalRatings;
    }

    public void setTotalRatings(Integer totalRatings) {
        this.totalRatings = totalRatings;
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Integer> getServiceablePinCodes() {
        return serviceablePinCodes;
    }

    public void setServiceablePinCodes(List<Integer> serviceablePinCodes) {
        this.serviceablePinCodes = serviceablePinCodes;
    }

    public String getFoodItemName() {
        return foodItemName;
    }

    public void setFoodItemName(String foodItemName) {
        this.foodItemName = foodItemName;
    }

    public Integer getFoodItemPrice() {
        return foodItemPrice;
    }

    public void setFoodItemPrice(Integer foodItemPrice) {
        this.foodItemPrice = foodItemPrice;
    }

    public Restaurant(String name, List<Integer> serviceablePinCodes, String foodItemName, Integer foodItemPrice) {
        this.name = name;
        this.serviceablePinCodes = serviceablePinCodes;
        this.foodItemName = foodItemName;
        this.foodItemPrice = foodItemPrice;
        this.avgRating = 0D;
        this.totalRatings = 0;
    }
}
