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

@WebServlet("/viewCart")
public class ViewCartServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);

        if (session == null) {
            resp.sendRedirect("login.html");
            return;
        }

        User u = (User) session.getAttribute("loggedInUser");

        if (u == null) {
            resp.sendRedirect("login.html");
            return;
        }

        int userId = u.getUser_id();

        CartDAO dao = new CartDAOImpl();

        // 👇 USING YOUR METHOD HERE
        List<Cart> cartItems = dao.getCartItems(userId);

        req.setAttribute("cartList", cartItems);

        req.getRequestDispatcher("cart.jsp").forward(req, resp);
    }
}
