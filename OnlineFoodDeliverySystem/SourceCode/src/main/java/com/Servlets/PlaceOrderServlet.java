package com.Servlets;

import java.io.IOException;
import java.util.List;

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

@WebServlet("/placeOrder")
public class PlaceOrderServlet extends HttpServlet {

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp)
	        throws ServletException, IOException {

	    String address = req.getParameter("address");

	    HttpSession session = req.getSession(false);
	    User u = (User) session.getAttribute("loggedInUser");

	    System.out.println("Delivery Address: " + address);

	    CartDAO dao = new CartDAOImpl();
	    List<Cart> cartItems = dao.getCartItems(u.getUser_id());

	    // (later we will store order in DB here)

	    dao.clearCart(u.getUser_id());

	    resp.sendRedirect("orderSuccess.jsp");
	}
}