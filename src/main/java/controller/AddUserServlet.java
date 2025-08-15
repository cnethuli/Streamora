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

@WebServlet("/adminAddUser")
public class AddUserServlet extends HttpServlet {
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
        String role = (session != null) ? (String) session.getAttribute("role") : null;

        if (role == null || !"admin".equalsIgnoreCase(role)) {
            request.setAttribute("errorMessage", "Admin access required.");
            response.sendRedirect("login");
            return;
        }

        request.getRequestDispatcher("/jsp/addUser.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        String role = (session != null) ? (String) session.getAttribute("role") : null;

        if (role == null || !"admin".equalsIgnoreCase(role)) {
            request.setAttribute("errorMessage", "Admin access required.");
            response.sendRedirect("login");
            return;
        }

        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String email = request.getParameter("email");
        String userRole = request.getParameter("role");

        if (username == null || username.trim().isEmpty() || password == null || password.trim().isEmpty() ||
            email == null || email.trim().isEmpty() || userRole == null || userRole.trim().isEmpty()) {
            request.setAttribute("errorMessage", "All fields are required.");
            request.getRequestDispatcher("/jsp/addUser.jsp").forward(request, response);
            return;
        }

        try {
            if (userDAO.getUserByUsername(username) != null) {
                request.setAttribute("errorMessage", "Username already exists.");
                request.getRequestDispatcher("/jsp/addUser.jsp").forward(request, response);
                return;
            }

            User user = new User();
            user.setUsername(username);
            user.setPassword(password); 
            user.setEmail(email);
            user.setRole(userRole);
            userDAO.addUser(user);

            response.sendRedirect("adminUserDashboard");
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("errorMessage", "Error adding user: " + e.getMessage());
            request.getRequestDispatcher("/jsp/addUser.jsp").forward(request, response);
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