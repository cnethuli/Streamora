
package controller;

import dao.EpisodeDAO;
import dao.UserDAO;
import dao.DBConnection;
import model.Episode;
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

@WebServlet("/episodes")
@SuppressWarnings("serial")
public class EpisodeController extends HttpServlet {
    private EpisodeDAO episodeDAO;
    private UserDAO userDAO;
    private Connection conn;

    @Override
    public void init() throws ServletException {
        try {
            conn = DBConnection.getConnection();
            episodeDAO = new EpisodeDAO();
            userDAO = new UserDAO(conn);
        } catch (Exception e) {
            throw new RuntimeException("Failed to initialize database connection", e);
        }
    }

    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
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
        }

        String seasonIdParam = request.getParameter("seasonId");
        if (seasonIdParam == null || seasonIdParam.trim().isEmpty()) {
            request.setAttribute("errorMessage", "Season ID is required.");
            request.getRequestDispatcher("/jsp/error.jsp").forward(request, response);
            return;
        }

        try {
            int seasonId = Integer.parseInt(seasonIdParam);
            List<Episode> episodeList = episodeDAO.getEpisodesBySeasonId(seasonId);
            request.setAttribute("episodeList", episodeList);
            RequestDispatcher dispatcher = request.getRequestDispatcher("/jsp/episodes.jsp");
            dispatcher.forward(request, response);
        } catch (NumberFormatException e) {
            request.setAttribute("errorMessage", "Invalid season ID.");
            request.getRequestDispatcher("/jsp/error.jsp").forward(request, response);
        } catch (Exception e) {
            request.setAttribute("errorMessage", "Error retrieving episodes: " + e.getMessage());
            request.getRequestDispatcher("/jsp/error.jsp").forward(request, response);
        }
    }
   
    

    @Override
    public void destroy() {
        try {
            if (conn != null && !conn.isClosed()) {
                conn.close();
            }
        } catch (java.sql.SQLException e) {
            // Connection closure error ignored
        }
    }
}



