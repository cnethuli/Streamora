package controller;


import dao.UserDAO;
import dao.SubscriptionDAO;
import model.User;
import model.Subscription;
import dao.DBConnection;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.Connection;

import javax.servlet.annotation.WebServlet;


@WebServlet("/profile")
public class ProfileServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String role = (String) request.getSession().getAttribute("role");
        if (!"viewer".equals(role)) {
            response.sendRedirect("jsp/accessDenied.jsp");
            return;
        }

        String username = (String) request.getSession().getAttribute("username");
        if (username == null) {
            response.sendRedirect("login");
            return;
        }

        try (Connection conn = DBConnection.getConnection()) {
            UserDAO userDAO = new UserDAO(conn);
            SubscriptionDAO subscriptionDAO = new SubscriptionDAO(conn);

            User user = userDAO.getUserByUsername(username);
            Subscription subscription = null;
            if (user.getSubscriptionId() != null) {
                subscription = subscriptionDAO.getSubscriptionById(user.getSubscriptionId());
            }

            request.setAttribute("user", user);
            request.setAttribute("subscription", subscription);

            RequestDispatcher dispatcher = request.getRequestDispatcher("jsp/profile.jsp");
            dispatcher.forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("errorMessage", "Error fetching profile data: " + e.getMessage());
            request.getRequestDispatcher("jsp/error.jsp").forward(request, response);
        }
    }
}
