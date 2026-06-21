package com.model;

import java.sql.Timestamp;

public class Restaurant {
	
	private int restaurant_id;
	private String restaurant_name;
	private String description;
	private String cuisine_type;
	private float rating;
	private String delivery_time;
	private int price_for_two;
	private String address;
	private String city;
	private String contact_number;
	private Timestamp opening_time;
	private String imageURL;
	private boolean is_active;
	
	public Restaurant() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Restaurant(String restaurant_name, String description, String cuisine_type, float rating,
			String delivery_time, int price_for_two, String address, String city, String contact_number,
			Timestamp opening_time, String imageURL ,boolean is_active) {
		super();
		this.restaurant_name = restaurant_name;
		this.description = description;
		this.cuisine_type = cuisine_type;
		this.rating = rating;
		this.delivery_time = delivery_time;
		this.price_for_two = price_for_two;
		this.address = address;
		this.city = city;
		this.contact_number = contact_number;
		this.opening_time = opening_time;
		this.imageURL = imageURL;
		this.is_active = is_active;

	}

	public Restaurant(int restaurant_id, String restaurant_name, String description, String cuisine_type, float rating,
			String delivery_time, int price_for_two, String address, String city, String contact_number,
			Timestamp opening_time, String imageURL, boolean is_active) {
		super();
		this.restaurant_id = restaurant_id;
		this.restaurant_name = restaurant_name;
		this.description = description;
		this.cuisine_type = cuisine_type;
		this.rating = rating;
		this.delivery_time = delivery_time;
		this.price_for_two = price_for_two;
		this.address = address;
		this.city = city;
		this.contact_number = contact_number;
		this.opening_time = opening_time;
		this.imageURL = imageURL;
		this.is_active = is_active;
	}

	public int getRestaurant_id() {
		return restaurant_id;
	}

	public void setRestaurant_id(int restaurant_id) {
		this.restaurant_id = restaurant_id;
	}

	public String getRestaurant_name() {
		return restaurant_name;
	}

	public void setRestaurant_name(String restaurant_name) {
		this.restaurant_name = restaurant_name;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getCuisine_type() {
		return cuisine_type;
	}

	public void setCuisine_type(String cuisine_type) {
		this.cuisine_type = cuisine_type;
	}

	public float getRating() {
		return rating;
	}

	public void setRating(float rating) {
		this.rating = rating;
	}

	public String getDelivery_time() {
		return delivery_time;
	}

	public void setDelivery_time(String delivery_time) {
		this.delivery_time = delivery_time;
	}

	public int getPrice_for_two() {
		return price_for_two;
	}

	public void setPrice_for_two(int price_for_two) {
		this.price_for_two = price_for_two;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getContact_number() {
		return contact_number;
	}

	public void setContact_number(String contact_number) {
		this.contact_number = contact_number;
	}

	public Timestamp getOpening_time() {
		return opening_time;
	}

	public void setOpening_time(Timestamp opening_time) {
		this.opening_time = opening_time;
	}


	public boolean isIs_active() {
		return is_active;
	}

	public void setIs_active(boolean is_active) {
		this.is_active = is_active;
	}

	public String getImageURL() {
		return imageURL;
	}

	public void setImageURL(String imageURL) {
		this.imageURL = imageURL;
	}

	@Override
	public String toString() {
		return "Restaurant [restaurant_id=" + restaurant_id + ", restaurant_name=" + restaurant_name + ", description="
				+ description + ", cuisine_type=" + cuisine_type + ", rating=" + rating + ", delivery_time="
				+ delivery_time + ", price_for_two=" + price_for_two + ", address=" + address + ", city=" + city
				+ ", contact_number=" + contact_number + ", opening_time=" + opening_time + ", imageURL=" + imageURL
				+ ", is_active=" + is_active + "]";
	}

	
	
	

}
