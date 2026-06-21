package com.Servlets;

import java.io.IOException;

import com.DAO.UserDAO;
import com.DAOImpl.UserDAOImpl;
import com.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;


@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet{

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String usernameOrEmail=req.getParameter("usernameOrEmail");
		String password=req.getParameter("password");
		
		UserDAO userDAO = new UserDAOImpl();

		User u = userDAO.getUserByUsernameOrEmail(usernameOrEmail);
		if(u != null && u.getPassword().equals(password)) {

		            // Create Session
		      HttpSession session = req.getSession();

		      session.setAttribute("loggedInUser", u);

		      System.out.println("Login Successful");

		      resp.sendRedirect("restaurant");

		  } else {

		       System.out.println("Invalid Credentials");

		       resp.sendRedirect("login.html");
		  }
	}
	
	

}
