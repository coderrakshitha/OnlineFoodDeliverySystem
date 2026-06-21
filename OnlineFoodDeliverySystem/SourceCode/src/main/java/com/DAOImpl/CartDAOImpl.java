package com.DAOImpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.DAO.CartDAO;
import com.model.Cart;
import com.utility.DBconnection;

public class CartDAOImpl implements CartDAO{
	
	private static final String INSERT_QUERY = "INSERT INTO cart(user_id, menu_id, quantity) VALUES(?,?,?)";
	private static final String UPDATE_QUERY = "UPDATE cart SET quantity=? WHERE cart_id=?";
	private static final String DELETE_QUERY = "DELETE FROM cart WHERE cart_id=?";
	private static final String SELECT_QUERY =
	        "SELECT c.cart_id, c.user_id, c.menu_id, c.quantity, c.added_at, " +
			"m.menu_name, m.image_url, m.price " +
			"FROM cart c " +
			"JOIN menu m ON c.menu_id = m.menu_id " +
			"WHERE c.user_id=?";
	private static final String SELECT_QUERY_02 =
			"SELECT c.cart_id, c.user_id, c.menu_id, c.quantity, c.added_at, " +
			 " m.menu_name, m.image_url, m.price " +
			"FROM cart c " +
			"JOIN menu m ON c.menu_id = m.menu_id " +
			"WHERE c.user_id=? AND c.menu_id=?";
	private static final String DELETE_QUERY_02 = "DELETE FROM cart WHERE user_id=?";
	private static final String SELECT_QUERY_03 =
		    "SELECT c.cart_id, c.user_id, c.menu_id, c.quantity, c.added_at, " +
		    "m.menu_name, m.image_url, m.price " +
		    "FROM cart c " +
		    "JOIN menu m ON c.menu_id = m.menu_id " +
		    "WHERE c.cart_id=?";
	
	@Override
	public void addItem(Cart c) {
		Connection con=DBconnection.getConnection();
		
		try {
			PreparedStatement pstmt=con.prepareStatement(INSERT_QUERY);
			
			pstmt.setInt(1, c.getUserId());
            pstmt.setInt(2, c.getMenuId());
            pstmt.setInt(3, c.getQuantity());
            
            int res=pstmt.executeUpdate();
            System.out.println(res);
            
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

	@Override
	public void updateItem(Cart c) {
		Connection con=DBconnection.getConnection();
		
		try {
			PreparedStatement pstmt=con.prepareStatement(UPDATE_QUERY);
			
			pstmt.setInt(1, c.getQuantity());
            pstmt.setInt(2, c.getCartId());

            int res=pstmt.executeUpdate();
            System.out.println(res);
            
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	@Override
	public void removeItem(int id) {
		Connection con=DBconnection.getConnection();
		
		try {
			PreparedStatement pstmt = con.prepareStatement(DELETE_QUERY);
			
			pstmt.setInt(1, id);

            int res=pstmt.executeUpdate();
            
            System.out.println(res);
            
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

	@Override
	public List<Cart> getCartItems(int userId) {
		List<Cart> cartItems = new ArrayList<>();
		Connection con=DBconnection.getConnection();
		
		try {
			PreparedStatement pstmt = con.prepareStatement(SELECT_QUERY);
			
			pstmt.setInt(1, userId);

            ResultSet res = pstmt.executeQuery();
            
            while(res.next()) {
            	Cart c=getItem(res);
            	cartItems.add(c);
            }
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return cartItems;
		
	}

	private Cart getItem(ResultSet res) throws SQLException {
		
		int cartId=res.getInt("cart_id");
		int userId=res.getInt("user_id");
		int menuId=res.getInt("menu_id");
		int quantity=res.getInt("quantity");
		Timestamp addedAt=res.getTimestamp("added_at");
		
		String name=res.getString("menu_name");
		String imageurl=res.getString("image_url");
		int price=res.getInt("price");
		
		Cart c = new Cart(cartId,userId,menuId,quantity,addedAt,name,imageurl,price);

	    return c;
	}
	
	@Override
	public Cart getCartItem(int userId, int menuId) {

	    Connection con = DBconnection.getConnection();
	    Cart c = null;

	    try {
	        PreparedStatement pstmt = con.prepareStatement(SELECT_QUERY_02);

	        pstmt.setInt(1, userId);
	        pstmt.setInt(2, menuId);

	        ResultSet res = pstmt.executeQuery();

	        if (res.next()) {
	            c = getItem(res);
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return c;
	}


	@Override
	public void clearCart(int userId) {
		
		Connection con=DBconnection.getConnection();
		
		try {
			PreparedStatement pstmt = con.prepareStatement(DELETE_QUERY_02);
			
			pstmt.setInt(1, userId);

			int res=pstmt.executeUpdate();
			System.out.println(res);
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

	@Override
	public Cart getCartById(int cartId) {
		Connection con = DBconnection.getConnection();
	    Cart c = null;
	    
	    PreparedStatement ps;
		try {
			ps = con.prepareStatement(SELECT_QUERY_03);
			
			ps.setInt(1, cartId);

	        ResultSet rs = ps.executeQuery();

	        if (rs.next()) {
	            c = getItem(rs);
	        }
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return c;
        
	}

}
