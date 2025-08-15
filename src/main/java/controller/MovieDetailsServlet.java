
package controller;

import dao.MovieDAO;
import dao.UserDAO;
import dao.DBConnection;
import model.Movie;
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

@WebServlet("/movielist")
@SuppressWarnings("serial")
public class MovieDetailsServlet extends HttpServlet {
    private MovieDAO movieDAO;
    private UserDAO userDAO;
    private Connection conn;

    @Override
    public void init() throws ServletException {
        try {
            conn = DBConnection.getConnection();
            movieDAO = new MovieDAO();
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

        String idParam = request.getParameter("id");
        if (idParam == null || idParam.trim().isEmpty()) {
            request.setAttribute("errorMessage", "Movie ID is required.");
            request.getRequestDispatcher("/jsp/error.jsp").forward(request, response);
            return;
        }

        try {
            int id = Integer.parseInt(idParam);
            Movie movie = movieDAO.getMovieById(id);
            if (movie != null) {
                request.setAttribute("movie", movie);
                RequestDispatcher dispatcher = request.getRequestDispatcher("/jsp/movieDetails.jsp");
                dispatcher.forward(request, response);
            } else {
                request.setAttribute("errorMessage", "Movie not found.");
                request.getRequestDispatcher("/jsp/error.jsp").forward(request, response);
            }
        } catch (NumberFormatException e) {
            request.setAttribute("errorMessage", "Invalid movie ID.");
            request.getRequestDispatcher("/jsp/error.jsp").forward(request, response);
        } catch (Exception e) {
            request.setAttribute("errorMessage", "Error retrieving movie: " + e.getMessage());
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
