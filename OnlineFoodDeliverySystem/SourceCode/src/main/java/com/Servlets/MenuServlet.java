package com.Servlets;

import java.io.IOException;
import java.util.List;

import com.DAOImpl.ManuDAOImpl;
import com.model.Menu;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/callMenu")
public class MenuServlet extends HttpServlet{

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
//		int id=Integer.parseInt(req.getParameter("restaurantid"));
		
		String id=req.getParameter("restaurantid");
		System.out.println("restaurantid:"+id);
		
		int rid=Integer.parseInt(id);
		
		HttpSession session = req.getSession();
		session.setAttribute("restaurantid", rid);
		
		
		ManuDAOImpl me=new ManuDAOImpl();
		List<Menu> menus=me.getMenuByRestaurantID(rid);
		
//		for(Menu menu:menus) {
//			System.out.println(menu);
//		}
		req.setAttribute("menus", menus);
		
		RequestDispatcher rd=req.getRequestDispatcher("menu.jsp");
		rd.forward(req, resp);
	}

}
