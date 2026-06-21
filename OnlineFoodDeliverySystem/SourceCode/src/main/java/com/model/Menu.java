package com.model;

public class Menu {
	
	private int menuID;
	private int restaurantID;
	private String menuName;
	private float ratings;
	private String description;
	private String imageURL;
	private int price;
	
	public Menu() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Menu(int restaurantID, String menuName, float ratings, String description, String imageURL, int price) {
		super();
		this.restaurantID = restaurantID;
		this.menuName = menuName;
		this.ratings = ratings;
		this.description = description;
		this.imageURL = imageURL;
		this.price = price;
	}

	public Menu(int menuID, int restaurantID, String menuName, float ratings, String description, String imageURL,
			int price) {
		super();
		this.menuID = menuID;
		this.restaurantID = restaurantID;
		this.menuName = menuName;
		this.ratings = ratings;
		this.description = description;
		this.imageURL = imageURL;
		this.price = price;
	}

	public int getMenuID() {
		return menuID;
	}

	public void setMenuID(int menuID) {
		this.menuID = menuID;
	}

	public int getRestaurantID() {
		return restaurantID;
	}

	public void setRestaurantID(int restaurantID) {
		this.restaurantID = restaurantID;
	}

	public String getMenuName() {
		return menuName;
	}

	public void setMenuName(String menuName) {
		this.menuName = menuName;
	}

	public float getRatings() {
		return ratings;
	}

	public void setRatings(float ratings) {
		this.ratings = ratings;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getImageURL() {
		return imageURL;
	}

	public void setImageURL(String imageURL) {
		this.imageURL = imageURL;
	}

	public int getPrice() {
		return price;
	}

	public void setPrice(int price) {
		this.price = price;
	}

	@Override
	public String toString() {
		return "Menu [menuID=" + menuID + ", restaurantID=" + restaurantID + ", menuName=" + menuName + ", ratings="
				+ ratings + ", description=" + description + ", imageURL=" + imageURL + ", price=" + price + "]";
	}
	
	
    
    
	
}
