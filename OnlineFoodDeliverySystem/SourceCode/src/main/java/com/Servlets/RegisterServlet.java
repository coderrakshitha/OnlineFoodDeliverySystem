package com.Servlets;

import java.io.IOException;

import com.DAOImpl.UserDAOImpl;
import com.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet{

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		String name=req.getParameter("username");
		String email=req.getParameter("email");
		String password=req.getParameter("password");
		String address=req.getParameter("address");
		String role=req.getParameter("role");
		
		User u=new User(name,password,email,address,role);
		
		UserDAOImpl userDAO=new UserDAOImpl();
		
		int status = userDAO.addUser(u);;

        if(status > 0){
            // SUCCESS → go to login page
            resp.sendRedirect("login.html");
        } else {
            resp.getWriter().print("Registration Failed");
        }
	}
	
	

}
