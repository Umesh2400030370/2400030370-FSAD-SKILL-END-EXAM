package com.klef.fsad.exam.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.klef.fsad.exam.model.Restaurant;
import com.klef.fsad.exam.repository.RestaurantRepository;

@Service
public class RestaurantService {

    @Autowired
    private RestaurantRepository restaurantRepository;

    public String addRestaurant(Restaurant restaurant) {
        if (restaurant.getRestaurantId() == 0) {
            return "Restaurant ID must be provided manually and cannot be null";
        }

        restaurantRepository.save(restaurant);
        return "Restaurant Added Successfully";
    }

    public List<Restaurant> getAllRestaurants() {
        return restaurantRepository.findAll();
    }
}