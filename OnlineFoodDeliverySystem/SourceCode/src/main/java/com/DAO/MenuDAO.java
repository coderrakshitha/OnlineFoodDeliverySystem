package com.DAO;

import java.util.List;

import com.model.Menu;

public interface MenuDAO {
	
//	void addMenu(Menu m);
	List<Menu> getMenuByRestaurantID(int id);
	

}
