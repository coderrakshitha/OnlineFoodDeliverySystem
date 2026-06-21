package com.Servlets;

import java.io.IOException;

import com.DAO.CartDAO;
import com.DAOImpl.CartDAOImpl;
import com.model.Cart;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/increaseQty")
public class IncreaseQtyServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        int cartId = Integer.parseInt(req.getParameter("cartId"));

        CartDAO dao = new CartDAOImpl();

        Cart c = dao.getCartById(cartId); // we will add this method next

        c.setQuantity(c.getQuantity() + 1);

        dao.updateItem(c);

        resp.sendRedirect("viewCart");
    }
}