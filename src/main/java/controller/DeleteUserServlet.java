package controller;

import dao.DBConnection;
import dao.UserDAO;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;

@WebServlet("/adminDeleteUser")
public class DeleteUserServlet extends HttpServlet {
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
            userDAO.deleteUser(id);
            response.sendRedirect("adminUserDashboard");
        } catch (NumberFormatException e) {
            request.setAttribute("errorMessage", "Invalid user ID.");
            response.sendRedirect("adminUserDashboard");
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("errorMessage", "Error deleting user: " + e.getMessage());
            response.sendRedirect("adminUserDashboard");
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request, response); 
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