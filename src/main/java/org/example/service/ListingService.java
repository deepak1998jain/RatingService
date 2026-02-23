package org.example.service;

import org.example.model.Restaurant;
import org.example.model.User;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import static org.example.Main.restaurants;
import static org.example.Main.users;

public class ListingService {

    public static List<Restaurant> show_restaurant(String userName, String sortBy) {
        User user = users.get(userName);
        Integer pinCode = user.getPinCode();
        List<Restaurant> result = new ArrayList<>();
        for(Restaurant rest: restaurants.values()){
            if(rest.getServiceablePinCodes().contains(pinCode)){
                result.add(rest);
            }
        }
        if(sortBy.equals("price")){
            result.sort(Comparator.comparingInt(Restaurant::getFoodItemPrice));
        } else if(sortBy.equals("rating")){
            System.out.println("Sorting by rating");
            result.sort(Comparator.comparingDouble(Restaurant::getAvgRating).reversed());
        }
        return result;
    }
}
