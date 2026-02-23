package org.example.service;

import org.example.model.Review;

import java.util.List;

import static org.example.Main.restaurants;
import static org.example.Main.reviews;

public class ReviewService {

    public static void create_review(String userName,String restaurantName,Integer Rating,String Comment) {
        reviews.get(restaurantName).add(new Review(userName,restaurantName,Double.valueOf(Rating),Comment));
        Double prevAvgRating = restaurants.get(restaurantName).getAvgRating();
        Integer prevRatingsCount = restaurants.get(restaurantName).getTotalRatings();
        Integer newRatingCount = prevRatingsCount + 1;
        restaurants.get(restaurantName).setTotalRatings(newRatingCount);
        Double newAvgRating = (prevAvgRating*prevRatingsCount + Rating)/newRatingCount;
        restaurants.get(restaurantName).setAvgRating(newAvgRating) ;
//        System.out.println(prevRatingsCount +" " + prevAvgRating + " " + newRatingCount + " " + newAvgRating);
        System.out.println("Review for " + restaurantName + " submitted successfully");
    }

    public static List<Review> show_rating(String restaurantName){
        return reviews.get(restaurantName);
    }
}
