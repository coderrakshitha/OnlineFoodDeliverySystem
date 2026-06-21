package com.DAO;

import java.util.List;

import com.model.Cart;

public interface CartDAO {
	
	void addItem(Cart c);
	void updateItem(Cart c);
	void removeItem(int id);
	List<Cart> getCartItems(int userId);
	Cart getCartItem(int userId, int menuId);
	void clearCart(int userId);
	Cart getCartById(int cartId);

}
