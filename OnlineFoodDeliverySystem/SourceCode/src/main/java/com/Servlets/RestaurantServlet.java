package com.Servlets;

import java.io.IOException;
import java.sql.Connection;
import java.util.List;

import com.DAOImpl.RestaurantDAOImpl;
import com.model.Restaurant;
import com.model.User;
import com.utility.DBconnection;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/restaurant")
public class RestaurantServlet extends HttpServlet{

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		 HttpSession session = req.getSession(false);

		    if(session == null) {
		        resp.sendRedirect("login.html");
		        return;
		    }

		    User u = (User) session.getAttribute("loggedInUser");

		    if(u == null) {
		        resp.sendRedirect("login.html");
		        return;
		    }

		    System.out.println("Logged In User: " + u.getUser_name());
		    
		    RestaurantDAOImpl resDAO=new RestaurantDAOImpl();
			List<Restaurant> allRestaurants=resDAO.getAllRestaurant();
			
			
			req.setAttribute("allRestaurants", allRestaurants);
			
			RequestDispatcher rd=req.getRequestDispatcher("restaurant.jsp");
			rd.forward(req, resp);

	}
	
	

}
