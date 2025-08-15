package controller;

import dao.SeasonDAO;
import dao.UserDAO;
import dao.DBConnection;
import model.Season;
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

@WebServlet("/seasons")
@SuppressWarnings("serial")
public class SeasonController extends HttpServlet {
    private SeasonDAO seasonDAO;
    private UserDAO userDAO;
    private Connection conn;

    @Override
    public void init() throws ServletException {
        try {
            conn = DBConnection.getConnection();
            seasonDAO = new SeasonDAO();
            userDAO = new UserDAO(conn);
        } catch (Exception e) {
            throw new RuntimeException("Failed to initialize database connection", e);
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("role") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        String role = (String) session.getAttribute("role");
        if ("viewer".equals(role)) {
            try {
                String username = (String) session.getAttribute("username");
                User user = userDAO.getUserByUsername(username);
                if (user.getSubscriptionId() == null) {
                    response.sendRedirect(request.getContextPath() + "/subscribe");
                    return;
                }
            } catch (Exception e) {
                request.setAttribute("errorMessage", "Error verifying subscription: " + e.getMessage());
                request.getRequestDispatcher("/jsp/error.jsp").forward(request, response);
                return;
            }
        } else if (!"contentManager".equals(role)) {
            response.sendRedirect("jsp/accessDenied.jsp");
            return;
        }

        String seriesIdParam = request.getParameter("seriesId");
        if (seriesIdParam == null || seriesIdParam.trim().isEmpty()) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Series ID is required.");
            return;
        }

        try {
            int seriesId = Integer.parseInt(seriesIdParam);
            List<Season> seasonList = seasonDAO.getSeasonsBySeriesId(seriesId);
            request.setAttribute("seasonList", seasonList);
            request.setAttribute("seriesId", seriesId);
            RequestDispatcher dispatcher = request.getRequestDispatcher("jsp/seasons.jsp");
            dispatcher.forward(request, response);
        } catch (NumberFormatException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid series ID.");
        } catch (Exception e) {
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Error retrieving seasons: " + e.getMessage());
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