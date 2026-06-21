package com.DAOImpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.DAO.RestaurantDAO;
import com.model.Restaurant;
import com.utility.DBconnection;

public class RestaurantDAOImpl implements RestaurantDAO{
	
	private static final String INSERT_QUERY="INSERT INTO restaurants(restaurant_name,description,cuisine_type,rating,delivery_time,price_for_two,address,city,contact_number,opening_time,image_url,is_active)"
			+ " VALUES(?,?,?,?,?,?,?,?,?,?,?,?) ";
	private static final String UPDATE_QUERY="UPDATE restaurants SET restaurant_name=?,description=?, cuisine_type=?,rating=?,delivery_time=?,price_for_two=? "
			+ " address=?,city=?,contact_number=?,opening_time=?,image_url=?,is_active=? WHERE restaurant_id=? ";
	private static final String SELECT_QUERY="SELECT * FROM restaurants WHERE restaurant_id=?";
	private static final String SELECT_QUERY_02="SELECT * FROM restaurants";
	private static final String DELETE_QUERY="DELETE FROM restaurants WHERE restaurant_id=?";

	@Override
	public void addRestaurant(Restaurant r) {
		
		Connection con=DBconnection.getConnection();
		
		try {
			PreparedStatement pstmt=con.prepareStatement(INSERT_QUERY);
			
			pstmt.setString(1, r.getRestaurant_name());
			pstmt.setString(2, r.getDescription());
			pstmt.setString(3, r.getCuisine_type());
			pstmt.setFloat(4, r.getRating());
			pstmt.setString(5, r.getDelivery_time());
			pstmt.setInt(6, r.getPrice_for_two());
			pstmt.setString(7, r.getAddress());
			pstmt.setString(8, r.getCity());
			pstmt.setString(9, r.getContact_number());
			pstmt.setTimestamp(10, r.getOpening_time());
			pstmt.setString(11, r.getImageURL());
			pstmt.setBoolean(12, r.isIs_active());
			
			int res=pstmt.executeUpdate();
			System.out.println(res);
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

	@Override
	public void updateRestaurant(Restaurant r) {
		
		Connection con=DBconnection.getConnection();
		
		try {
			PreparedStatement pstmt=con.prepareStatement(UPDATE_QUERY);
			
			pstmt.setString(1, r.getRestaurant_name());
			pstmt.setString(2, r.getDescription());
			pstmt.setString(3, r.getCuisine_type());
			pstmt.setFloat(4, r.getRating());
			pstmt.setString(5, r.getDelivery_time());
			pstmt.setInt(6, r.getPrice_for_two());
			pstmt.setString(7, r.getAddress());
			pstmt.setString(8, r.getCity());
			pstmt.setString(9, r.getContact_number());
			pstmt.setTimestamp(10, r.getOpening_time());
			pstmt.setString(11, r.getImageURL());
			pstmt.setBoolean(12, r.isIs_active());
			pstmt.setInt(13, r.getRestaurant_id());
			
			int res=pstmt.executeUpdate();
			System.out.println(res);
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	@Override
	public void deleteRetaurant(int id) {
		
		Connection con=DBconnection.getConnection();
		
		try {
			PreparedStatement pstmt=con.prepareStatement(DELETE_QUERY);
			
			pstmt.setInt(1, id);
			
			int res=pstmt.executeUpdate();
			System.out.println(res);
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	@Override
	public Restaurant getRestaurant(int id) {
		Restaurant r=null;
		Connection con=DBconnection.getConnection();
		
		try {
			PreparedStatement pstmt=con.prepareStatement(SELECT_QUERY);
			
			pstmt.setInt(1, id);
			
			ResultSet result=pstmt.executeQuery();
			
			while(result.next()) {
				r=getUserByResult(result);
			}
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return r;
	}

	private Restaurant getUserByResult(ResultSet result) throws SQLException {
		
		int id=result.getInt("restaurant_id");
		String name=result.getString("restaurant_name");
		String description=result.getString("description");
		String cuisinType=result.getString("cuisine_type");
		float rating=result.getFloat("rating");
		String deliveryTime=result.getString("delivery_time");
		int priceForTwo=result.getInt("price_for_two");
		String address=result.getString("address");
		String city=result.getString("city");
		String contactNumber=result.getString("contact_number");
		Timestamp openingTime=result.getTimestamp("opening_time");
		String imageURL=result.getString("image_url");
		boolean isActive=result.getBoolean("is_active");
		
		Restaurant r=new Restaurant(id,name,description,cuisinType,rating, deliveryTime,priceForTwo,
				address,city,contactNumber,openingTime,imageURL,isActive);
		return r;
		
	}

	@Override
	public List<Restaurant> getAllRestaurant() {
		ArrayList list=new ArrayList<Restaurant>();
		Restaurant r=null;
		Connection con=DBconnection.getConnection();
		
		try {
			PreparedStatement pstmt=con.prepareStatement(SELECT_QUERY_02);
			
			ResultSet result=pstmt.executeQuery();
			
			while(result.next()) {
				r=getUserByResult(result);
				list.add(r);
			}
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return list;
	}

}
