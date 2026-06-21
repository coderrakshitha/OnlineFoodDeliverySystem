package com.test;

import java.sql.Connection;
import java.sql.Timestamp;
import java.util.List;
import java.util.Scanner;

import com.DAO.CartDAO;
import com.DAOImpl.CartDAOImpl;
import com.DAOImpl.ManuDAOImpl;
import com.DAOImpl.RestaurantDAOImpl;
import com.model.Cart;
import com.model.Menu;
import com.model.Restaurant;
import com.utility.DBconnection;

public class Testing {

	public static void main(String[] args) {
		
         Connection con=DBconnection.getConnection();
         System.out.println("con established");
		
		Scanner scan=new Scanner(System.in);
		
//		private String restaurant_name;
//		private String description;
//		private String cuisine_type;
//		private float rating;
//		private String delivery_time;
//		private int price_for_two;
//		private String address;
//		private String city;
//		private String contact_number;
//		private Timestamp opening_time;
//		private Timestamp closing_time;
//		private boolean is_active;
		
//		System.out.println("name");
//		String name=scan.nextLine();
//		
//		System.out.println("description ");
//		String description=scan.nextLine();
//		System.out.println("cuisine");
//		String cuisine=scan.nextLine();
//		System.out.println("rating");
//		float rating=scan.nextFloat();
//		scan.nextLine();
//		System.out.println("delivery time");
//		String delivery =scan.nextLine();
//		
//		Restaurant r=new Restaurant(name,description,cuisine,rating,delivery,0,null,null,null,null,null,true);
//		RestaurantDAOImpl r1=new RestaurantDAOImpl();
//		r1.addRestaurant(r);
//		System.out.println("res added");
		
//		RestaurantDAOImpl resDAO=new RestaurantDAOImpl();
//        List<Restaurant> allRestaurants=resDAO.getAllRestaurant();
//		
//		for(Restaurant allRestaurant:allRestaurants) {
//			System.out.println(allRestaurant);
//		}
//		
//		ManuDAOImpl me=new ManuDAOImpl();
//		List<Menu> menus=me.getMenuByRestaurantID(2);
//		
//		for(Menu menu:menus) {
//			System.out.println(menu);
//		}
		
		CartDAO cartDAO = new CartDAOImpl();

		Cart cart = new Cart();

		cart.setUserId(1);
		cart.setMenuId(2);
		cart.setQuantity(1);

		cartDAO.addItem(cart);
	}
}

