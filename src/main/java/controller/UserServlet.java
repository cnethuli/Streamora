package controller;

import dao.UserDAO;
import dao.SubscriptionDAO;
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
import java.util.List;

@WebServlet("/user")
@SuppressWarnings("serial")
public class UserServlet extends HttpServlet {
    private UserDAO userDAO;
    private SubscriptionDAO subscriptionDAO;
    private Connection conn;

    @Override
    public void init() {
        try {
            conn = DBConnection.getConnection();
            userDAO = new UserDAO(conn);
            subscriptionDAO = new SubscriptionDAO(conn);
        } catch (Exception e) {
            throw new RuntimeException("Failed to initialize database connection", e);
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || !"admin".equals(session.getAttribute("role"))) {
            response.sendRedirect("jsp/accessDenied.jsp");
            return;
        }

        String action = request.getParameter("action");
        if (action == null) action = "list";

        switch (action) {
            case "edit":
                int id = Integer.parseInt(request.getParameter("id"));
                User user = userDAO.getUserById(id);
                List<model.Subscription> subscriptions = subscriptionDAO.getAllSubscriptions();
                request.setAttribute("user", user);
                request.setAttribute("subscriptions", subscriptions);
                RequestDispatcher dispatcher = request.getRequestDispatcher("jsp/editUser.jsp");
                dispatcher.forward(request, response);
                break;
            case "delete":
                int deleteId = Integer.parseInt(request.getParameter("id"));
                userDAO.deleteUser(deleteId);
                response.sendRedirect("adminUserDashboard");
                break;
            default:
                response.sendRedirect("adminUserDashboard");
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || !"admin".equals(session.getAttribute("role"))) {
            response.sendRedirect("jsp/accessDenied.jsp");
            return;
        }

        String action = request.getParameter("action");
        if ("edit".equals(action)) {
            User user = new User();
            user.setId(Integer.parseInt(request.getParameter("id")));
            user.setUsername(request.getParameter("username"));
            user.setEmail(request.getParameter("email"));
            String subscriptionId = request.getParameter("subscriptionId");
            user.setSubscriptionId(subscriptionId.isEmpty() ? null : Integer.parseInt(subscriptionId));
            String role = request.getParameter("role");
            if (role == null || role.isEmpty()) {
                user.setRole(userDAO.getUserById(user.getId()).getRole()); 
            } else {
                user.setRole(role);
            }
            userDAO.updateUser(user);
        }

        response.sendRedirect("adminUserDashboard");
    }

    @Override
    public void destroy() {
        try {
            if (conn != null && !conn.isClosed()) {
                conn.close();
            }
        } catch (java.sql.SQLException e) {
            e.printStackTrace();
        }
    }
}