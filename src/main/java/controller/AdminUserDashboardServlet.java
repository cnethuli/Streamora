package controller;

import dao.DBConnection;
import dao.UserDAO;
import model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/adminUserDashboard")
public class AdminUserDashboardServlet extends HttpServlet {
    private Connection conn;
    private UserDAO userDAO;

    @Override
    public void init() throws ServletException {
        try {
            conn = DBConnection.getConnection();
            userDAO = new UserDAO(conn);
        } catch (Exception e) {
            throw new ServletException("Failed to initialize database connection", e);
        }
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false); 
        String username = (session != null) ? (String) session.getAttribute("username") : null;
        String role = (session != null) ? (String) session.getAttribute("role") : null;

        // Debug: Print session details
        System.out.println("Session: " + (session != null ? session.getId() : "null"));
        System.out.println("Username: " + username + ", Role: " + role);

        // Check if user is logged in and has admin role
        if (username == null || role == null) {
            request.setAttribute("errorMessage", "Session expired or not logged in. Please log in again.");
            response.sendRedirect("login");
            return;
        }
        if (!"admin".equalsIgnoreCase(role)) {
            request.setAttribute("errorMessage", "Access denied: Admin role required. Current role: " + role);
            response.sendRedirect("login");
            return;
        }

        try {
            // Fetch all users
            List<User> users = userDAO.getAllUsers();
            request.setAttribute("users", users);

            // Forward to JSP
            request.getRequestDispatcher("/jsp/adminUserDashboard.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("errorMessage", "Error retrieving users: " + e.getMessage());
            request.getRequestDispatcher("/jsp/adminUserDashboard.jsp").forward(request, response);
        }
    }

    @Override
    public void destroy() {
        try {
            if (conn != null && !conn.isClosed()) {
                conn.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}