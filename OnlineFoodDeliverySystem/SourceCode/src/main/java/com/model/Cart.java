package com.model;

import java.sql.Timestamp;

public class Cart {
	
	private int cartId;
    private int userId;
    private int menuId;
    private int quantity;
    private Timestamp addedAt;
    private String menuName;
    private String imageURL;
    private int price;
    
	public Cart() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Cart(int userId, int menuId, int quantity) {
		super();
		this.userId = userId;
		this.menuId = menuId;
		this.quantity = quantity;
	}

	public Cart(int cartId, int userId, int menuId, int quantity, Timestamp addedAt) {
		super();
		this.cartId = cartId;
		this.userId = userId;
		this.menuId = menuId;
		this.quantity = quantity;
		this.addedAt = addedAt;
	}
	
	
    
	public Cart(int cartId, int userId, int menuId, int quantity, Timestamp addedAt, String menuName, String imageURL,
			int price) {
		super();
		this.cartId = cartId;
		this.userId = userId;
		this.menuId = menuId;
		this.quantity = quantity;
		this.addedAt = addedAt;
		this.menuName = menuName;
		this.imageURL = imageURL;
		this.price = price;
	}

	public int getCartId() {
		return cartId;
	}

	public void setCartId(int cartId) {
		this.cartId = cartId;
	}

	public int getUserId() {
		return userId;
	}

	public void setUserId(int userId) {
		this.userId = userId;
	}

	public int getMenuId() {
		return menuId;
	}

	public void setMenuId(int menuId) {
		this.menuId = menuId;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	public Timestamp getAddedAt() {
		return addedAt;
	}

	public void setAddedAt(Timestamp addedAt) {
		this.addedAt = addedAt;
	}

	
	public String getMenuName() {
		return menuName;
	}

	public void setMenuName(String menuName) {
		this.menuName = menuName;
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
		return "Cart [cartId=" + cartId + ", userId=" + userId + ", menuId=" + menuId + ", quantity=" + quantity
				+ ", addedAt=" + addedAt + "]";
	}
    
    
}
