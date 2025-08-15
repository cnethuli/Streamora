package controller;

import dao.SubscriptionDAO;
import dao.UserDAO;
import model.Subscription;
import dao.DBConnection;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.sql.Connection;
import java.util.List;

@WebServlet({"/subscribe", "/viewerSubscriptions", "/viewerEditSubscription", "/viewerDeleteSubscription"})
@SuppressWarnings("serial")
public class SubscriptionServlet extends HttpServlet {
    private SubscriptionDAO subscriptionDAO;
    private UserDAO userDAO;
    private Connection conn;

    @Override
    public void init() {
        try {
            conn = DBConnection.getConnection();
            subscriptionDAO = new SubscriptionDAO(conn);
            userDAO = new UserDAO(conn);
        } catch (Exception e) {
            throw new RuntimeException("Failed to initialize database connection", e);
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        String servletPath = request.getServletPath();

        if (session == null || !"viewer".equals(session.getAttribute("role"))) {
            response.sendRedirect("login");
            return;
        }

        String username = (String) session.getAttribute("username");
        model.User user = userDAO.getUserByUsername(username);

        if ("/subscribe".equals(servletPath)) {
            List<Subscription> subscriptions = subscriptionDAO.getAllSubscriptions();
            request.setAttribute("subscriptions", subscriptions);
            request.getRequestDispatcher("/jsp/subscribe.jsp").forward(request, response);
        } else if ("/viewerSubscriptions".equals(servletPath)) {
            Subscription currentSubscription = user.getSubscriptionId() != null ? subscriptionDAO.getSubscriptionById(user.getSubscriptionId()) : null;
            List<Subscription> subscriptions = subscriptionDAO.getAllSubscriptions();
            request.setAttribute("currentSubscription", currentSubscription);
            request.setAttribute("subscriptions", subscriptions);
            request.getRequestDispatcher("/jsp/viewerSubscription.jsp").forward(request, response);
        } else if ("/viewerEditSubscription".equals(servletPath)) {
            List<Subscription> subscriptions = subscriptionDAO.getAllSubscriptions();
            request.setAttribute("subscriptions", subscriptions);
            request.setAttribute("currentSubscriptionId", user.getSubscriptionId());
            request.getRequestDispatcher("/jsp/editViewerSubscription.jsp").forward(request, response);
        } else if ("/viewerDeleteSubscription".equals(servletPath)) {
            if (user.getSubscriptionId() != null) {
                userDAO.clearUserSubscription(user.getId());
                session.removeAttribute("activeSubscription");
            }
            response.sendRedirect("viewerSubscriptions");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        String servletPath = request.getServletPath();

        if (session == null || !"viewer".equals(session.getAttribute("role"))) {
            response.sendRedirect("login");
            return;
        }

        String username = (String) session.getAttribute("username");
        model.User user = userDAO.getUserByUsername(username);

        if ("/subscribe".equals(servletPath)) {
            String subscriptionIdStr = request.getParameter("subscriptionId");
            if (subscriptionIdStr == null || subscriptionIdStr.isEmpty()) {
                request.setAttribute("error", "Please select a subscription plan.");
                doGet(request, response);
                return;
            }
            try {
                int subscriptionId = Integer.parseInt(subscriptionIdStr);
                Subscription selectedPlan = subscriptionDAO.getSubscriptionById(subscriptionId);
                if (selectedPlan == null) {
                    request.setAttribute("error", "Selected subscription does not exist.");
                    doGet(request, response);
                    return;
                }
                boolean updated = userDAO.applySubscriptionToUser(username, subscriptionId);
                if (updated) {
                    session.setAttribute("activeSubscription", selectedPlan);
                    request.setAttribute("subscription", selectedPlan);
                    request.getRequestDispatcher("/jsp/subscriptionSuccess.jsp").forward(request, response);
                } else {
                    request.setAttribute("error", "Failed to update subscription.");
                    doGet(request, response);
                }
            } catch (NumberFormatException e) {
                request.setAttribute("error", "Invalid subscription ID.");
                doGet(request, response);
            }
        } else if ("/viewerEditSubscription".equals(servletPath)) {
            String subscriptionIdStr = request.getParameter("subscriptionId");
            if (subscriptionIdStr == null || subscriptionIdStr.isEmpty()) {
                request.setAttribute("errorMessage", "Please select a subscription plan.");
                doGet(request, response);
                return;
            }
            try {
                int subscriptionId = Integer.parseInt(subscriptionIdStr);
                Subscription selectedPlan = subscriptionDAO.getSubscriptionById(subscriptionId);
                if (selectedPlan == null) {
                    request.setAttribute("errorMessage", "Selected subscription does not exist.");
                    doGet(request, response);
                    return;
                }
                boolean updated = userDAO.updateUserSubscription(user.getId(), subscriptionId);
                if (updated) {
                    session.setAttribute("activeSubscription", selectedPlan);
                    request.setAttribute("subscription", selectedPlan);
                    request.getRequestDispatcher("/jsp/subscriptionSuccess.jsp").forward(request, response);
                } else {
                    request.setAttribute("errorMessage", "Failed to update subscription.");
                    doGet(request, response);
                }
            } catch (NumberFormatException e) {
                request.setAttribute("errorMessage", "Invalid subscription ID.");
                doGet(request, response);
            }
        }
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