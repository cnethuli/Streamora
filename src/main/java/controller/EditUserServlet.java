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

@WebServlet("/adminEditUser")
public class EditUserServlet extends HttpServlet {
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

        String idParam = request.getParameter("id");
        if (idParam == null || idParam.trim().isEmpty()) {
            request.setAttribute("errorMessage", "User ID is required.");
            response.sendRedirect("adminUserDashboard");
            return;
        }

        try {
            int id = Integer.parseInt(idParam);
            User user = userDAO.getUserById(id);

            if (user == null) {
                request.setAttribute("errorMessage", "User not found.");
                response.sendRedirect("adminUserDashboard");
                return;
            }

            request.setAttribute("user", user);
            request.getRequestDispatcher("/jsp/editUserAdmin.jsp").forward(request, response);
        } catch (NumberFormatException e) {
            request.setAttribute("errorMessage", "Invalid user ID.");
            response.sendRedirect("adminUserDashboard");
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("errorMessage", "Error fetching user: " + e.getMessage());
            response.sendRedirect("adminUserDashboard");
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        String role = (session != null) ? (String) session.getAttribute("role") : null;

        if (role == null || !"admin".equalsIgnoreCase(role)) {
            request.setAttribute("errorMessage", "Admin access required.");
            response.sendRedirect("login");
            return;
        }

        String idParam = request.getParameter("id");
        String username = request.getParameter("username");
        String email = request.getParameter("email");
        String userRole = request.getParameter("role");

        if (idParam == null || username == null || username.trim().isEmpty() ||
            email == null || email.trim().isEmpty() || userRole == null || userRole.trim().isEmpty()) {
            request.setAttribute("errorMessage", "All fields are required.");
            request.getRequestDispatcher("/jsp/editUserAdmin.jsp").forward(request, response);
            return;
        }

        try {
            int id = Integer.parseInt(idParam);
            User user = userDAO.getUserById(id);

            if (user == null) {
                request.setAttribute("errorMessage", "User not found.");
                response.sendRedirect("adminUserDashboard");
                return;
            }

            user.setUsername(username);
            user.setEmail(email);
            user.setRole(userRole);
            userDAO.updateUser(user);

            response.sendRedirect("adminUserDashboard");
        } catch (NumberFormatException e) {
            request.setAttribute("errorMessage", "Invalid user ID.");
            request.getRequestDispatcher("/jsp/editUserAdmin.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("errorMessage", "Error updating user: " + e.getMessage());
            request.getRequestDispatcher("/jsp/editUserAdmin.jsp").forward(request, response);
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