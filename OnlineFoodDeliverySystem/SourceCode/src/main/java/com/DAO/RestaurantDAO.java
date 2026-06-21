package com.DAO;

import java.util.List;

import com.model.Restaurant;

public interface RestaurantDAO {
	
	void addRestaurant(Restaurant r);
	void updateRestaurant(Restaurant r);
	void deleteRetaurant(int id);
	Restaurant getRestaurant(int id);
	List<Restaurant> getAllRestaurant();

}
