package org.example;

import org.example.model.Restaurant;
import org.example.model.Review;
import org.example.model.User;
import org.example.service.ListingService;
import org.example.service.RegistrationService;
import org.example.service.ReviewService;

import java.util.*;

public class Main {

    public static final Map<String,User> users = new HashMap<>();
    public static final Map<String,Restaurant> restaurants = new HashMap<>();
    public static final Map<String,List<Review>> reviews = new HashMap<>();
    public static void main(String[] args) {

        registerUser("Pralove", "M", "phoneNumber-1", 560035);
        registerUser("Nitesh", "M", "phoneNumber-2", 560088);
        registerUser("Vatsal", "M",  "phoneNumber-3", 560088);

        registerRestaurant("Food Court-1", new ArrayList<>(List.of(560088,560035)),"NI Thali", 100);
        registerRestaurant("Food Court-2", new ArrayList<>(List.of(560088)),"Burger", 120);
        registerRestaurant("Food Court-3", new ArrayList<>(List.of(560035)),"SI Thali", 100);

        System.out.println(show_restaurant("Pralove", "price").toString());

        create_review("Pralove", "Food Court-1", 5, "Good Food");
        create_review("Vatsal", "Food Court-1", 1, "Good Food");
        create_review("Nitesh", "Food Court-1", 4, "Nice Food");

        System.out.println(show_restaurant("Pralove", "rating").toString());
        System.out.println(show_rating("Food Court-1").toString());

    }

    public static void registerUser(String name, String gender, String phoneNumber, int pinCode) {
        RegistrationService.registerUser(name, gender, phoneNumber, pinCode);
    }

    public static void registerRestaurant(String restaurantName, List<Integer> serviceablePinCodes, String foodItemName, Integer foodItemPrice) {
        RegistrationService.registerRestaurant(restaurantName, serviceablePinCodes,foodItemName, foodItemPrice);
    }

    public static void create_review(String userName,String restaurantName,Integer Rating,String Comment) {
        ReviewService.create_review(userName,restaurantName,Rating,Comment);
    }

    public static List<Restaurant> show_restaurant(String userName,String sortBy) {
        return ListingService.show_restaurant(userName,sortBy);
    }

    public static List<Review> show_rating(String restaurantName){
        return ReviewService.show_rating(restaurantName);
    }


}