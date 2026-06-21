package com.DAOImpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.DAO.MenuDAO;
import com.model.Menu;
import com.utility.DBconnection;

public class ManuDAOImpl implements MenuDAO {
	
	private static final String QUERY="SELECT * FROM menu WHERE restaurant_id=?";

	@Override
	public List<Menu> getMenuByRestaurantID(int id) {
		ArrayList<Menu> list=new ArrayList<Menu>();
		Connection con=DBconnection.getConnection();
		Menu m=null;
		
		try {
			PreparedStatement pstmt=con.prepareStatement(QUERY);
			
			pstmt.setInt(1, id);
			
			ResultSet res=pstmt.executeQuery();
			
			while(res.next()) {
				m=getMenuByRestaurant(res);
				list.add(m);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return list;
	}

	private Menu getMenuByRestaurant(ResultSet res) throws SQLException {
		
		int id=res.getInt("menu_id");
		int res_id=res.getInt("restaurant_id");
		String name=res.getString("menu_name");
		float ratings=res.getFloat("ratings");
		String desc=res.getString("description");
		String image=res.getString("image_url");
		int price=res.getInt("price");
		
		Menu m=new Menu(id,res_id,name,ratings,desc,image,price);
		return m;
		
	}

}
