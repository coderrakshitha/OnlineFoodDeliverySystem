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

@WebServlet("/decreaseQty")
public class DecreaseQtyServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        int cartId = Integer.parseInt(req.getParameter("cartId"));

        CartDAO dao = new CartDAOImpl();

        Cart c = dao.getCartById(cartId);

        int qty = c.getQuantity();

        if (qty > 1) {
            c.setQuantity(qty - 1);
            dao.updateItem(c);
        } else {
            dao.removeItem(cartId); // remove if qty becomes 0
        }

        resp.sendRedirect("viewCart");
    }
}