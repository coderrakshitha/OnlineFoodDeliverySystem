package com.Servlets;

import java.io.IOException;
import java.util.List;

import com.DAOImpl.CartDAOImpl;
import com.model.Cart;
import com.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/checkout")
public class CheckoutServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);

        if (session == null || session.getAttribute("loggedInUser") == null) {
            resp.sendRedirect("login.html");
            return;
        }

        User u = (User) session.getAttribute("loggedInUser");

        CartDAOImpl dao = new CartDAOImpl();
        List<Cart> cartItems = dao.getCartItems(u.getUser_id());

        req.setAttribute("user", u);
        req.setAttribute("cartList", cartItems);

        req.getRequestDispatcher("checkout.jsp").forward(req, resp);
    }
}

