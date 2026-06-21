package com.Servlets;

import java.io.IOException;

import com.DAO.CartDAO;
import com.DAOImpl.CartDAOImpl;
import com.model.Cart;
import com.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/addToCart")
public class CartServlet extends HttpServlet{

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		int menuId = Integer.parseInt(req.getParameter("menuId"));
		int restaurantId = Integer.parseInt(req.getParameter("restaurantId"));
	
		HttpSession session = req.getSession(false);

        if(session == null) {
            resp.sendRedirect("login.html");
            return;
        }
        
        // Get Logged In User
        User u = (User) session.getAttribute("loggedInUser");

        if(u == null) {
            resp.sendRedirect("login.html");
            return;
        }

        int userId = u.getUser_id();

        CartDAO cartDAO = new CartDAOImpl();

        // Check whether item already exists in cart
        Cart cartItem = cartDAO.getCartItem(userId, menuId);

        if(cartItem != null) {

            // Increase Quantity
            cartItem.setQuantity(cartItem.getQuantity() + 1);

            cartDAO.updateItem(cartItem);

            System.out.println("Quantity Updated");

        } else {

            // New Cart Item
            Cart cart = new Cart();

            cart.setUserId(userId);
            cart.setMenuId(menuId);
            cart.setQuantity(1);

            cartDAO.addItem(cart);

            System.out.println("Item Added To Cart");
        }

        // Stay on menu page
        resp.sendRedirect("callMenu?restaurantid=" + restaurantId);
    }
	
}
	
	


