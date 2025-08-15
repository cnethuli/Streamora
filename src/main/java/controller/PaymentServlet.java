package controller;

import dao.PaymentDAO;
import dao.SubscriptionDAO;
import dao.UserDAO;
import model.Payment;
import model.User;
import model.Subscription;
import dao.DBConnection;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.UUID;

@WebServlet("/payment")
public class PaymentServlet extends HttpServlet {
    private PaymentDAO paymentDAO;
    private SubscriptionDAO subscriptionDAO;
    private UserDAO userDAO;

    @Override
    public void init() {
        try {
            Connection conn = DBConnection.getConnection();
            paymentDAO = new PaymentDAO();
            subscriptionDAO = new SubscriptionDAO(conn);
            userDAO = new UserDAO(conn);
        } catch (Exception e) {
            throw new RuntimeException("Failed to initialize DAOs", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        String username = (String) session.getAttribute("username");

        if (username == null) {
            response.sendRedirect("login");
            return;
        }

        String cardNumber = request.getParameter("cardNumber");
        String expiry = request.getParameter("expiry");
        String cvv = request.getParameter("cvv");
        String subscriptionIdStr = request.getParameter("subscriptionId");

        if (cardNumber == null || expiry == null || cvv == null || subscriptionIdStr == null) {
            request.setAttribute("errorMessage", "Missing required fields.");
            request.getRequestDispatcher("/jsp/subscriptionSuccess.jsp").forward(request, response);
            return;
        }

        try {
            int subscriptionId = Integer.parseInt(subscriptionIdStr);
            Subscription subscription = subscriptionDAO.getSubscriptionById(subscriptionId);
            User user = userDAO.getUserByUsername(username);

            if (user == null || subscription == null) {
                request.setAttribute("errorMessage", "Invalid user or subscription.");
                request.getRequestDispatcher("/jsp/subscriptionSuccess.jsp").forward(request, response);
                return;
            }

            // Generate a fake transaction ID (simulate success)
            String transactionId = UUID.randomUUID().toString();

            // Create payment object
            Payment payment = new Payment();
            payment.setUserId(user.getId());
            payment.setSubscriptionId(subscription.getId());
            payment.setAmount(subscription.getPrice());
            payment.setPaymentStatus("SUCCESS");
            payment.setTransactionId(transactionId);
            payment.setPaymentDate(new Timestamp(System.currentTimeMillis()));

            // Insert payment
            paymentDAO.addPayment(payment);

            // Update user's subscription
            userDAO.updateUserSubscription(user.getId(), subscription.getId());

            session.removeAttribute("activeSubscription");
            request.setAttribute("subscriptionName", subscription.getPlanName());
            request.getRequestDispatcher("/jsp/success.jsp").forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("errorMessage", "Payment failed: " + e.getMessage());
            request.getRequestDispatcher("/jsp/subscriptionSuccess.jsp").forward(request, response);
        }
    }
}
