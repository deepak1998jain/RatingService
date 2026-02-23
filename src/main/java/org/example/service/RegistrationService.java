package org.example.service;

import org.example.model.Restaurant;
import org.example.model.User;

import java.util.ArrayList;
import java.util.List;

import static org.example.Main.*;

public class RegistrationService {

    public static void registerUser(String name, String gender, String phoneNumber, int pinCode) {
        users.put(name,new User(gender,name,phoneNumber,pinCode));
        System.out.println("User " + name + " registered successfully");
    }

    public static void registerRestaurant(String restaurantName, List<Integer> serviceablePinCodes, String foodItemName, Integer foodItemPrice) {
        restaurants.put(restaurantName,new Restaurant(restaurantName,serviceablePinCodes,foodItemName,foodItemPrice));
        reviews.put(restaurantName,new ArrayList<>());
        System.out.println("RestaurantName " + restaurantName + " registered successfully");
    }
}
