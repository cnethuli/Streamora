package controller;

import dao.UserDAO;
import dao.DBConnection;
import model.User;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;

@WebServlet("/login")
@SuppressWarnings("serial")
public class LoginServlet extends HttpServlet {
    private Connection conn;
    private UserDAO userDAO;

    @Override
    public void init() {
        try {
            conn = DBConnection.getConnection();
            userDAO = new UserDAO(conn);
        } catch (Exception e) {
            throw new RuntimeException("Failed to initialize database connection", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        if (username == null || username.trim().isEmpty() || password == null || password.trim().isEmpty()) {
            request.setAttribute("errorMessage", "Username and password are required.");
            RequestDispatcher dispatcher = request.getRequestDispatcher("jsp/login.jsp");
            dispatcher.forward(request, response);
            return;
        }

        try {
            User user = userDAO.getUserByUsername(username);
            if (user == null) {
                request.setAttribute("errorMessage", "Invalid username or password.");
                RequestDispatcher dispatcher = request.getRequestDispatcher("jsp/login.jsp");
                dispatcher.forward(request, response);
                return;
            }

            // Check for each role
            String role = user.getRole();
            if (userDAO.isValidUser(username, password, role)) {
                HttpSession session = request.getSession();
                session.setAttribute("role", role);
                session.setAttribute("username", username);
                session.setAttribute("userId", user.getId());

                if ("viewer".equals(role) || "contentManager".equals(role)) {
                    response.sendRedirect("movies");
                } else if ("admin".equals(role)) {
                    response.sendRedirect("adminUserDashboard");
                }
                return;
            }

            request.setAttribute("errorMessage", "Invalid username or password.");
            RequestDispatcher dispatcher = request.getRequestDispatcher("jsp/login.jsp");
            dispatcher.forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
            throw new ServletException("Error during login", e);
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        RequestDispatcher dispatcher = request.getRequestDispatcher("jsp/login.jsp");
        dispatcher.forward(request, response);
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