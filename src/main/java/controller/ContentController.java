
package controller;

import dao.MovieDAO;
import model.Movie;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

@WebServlet("/movies")
@SuppressWarnings("serial")
public class ContentController extends HttpServlet {
    private MovieDAO movieDAO;

    @Override
    public void init() throws ServletException {
        movieDAO = new MovieDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("role") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        String query = request.getParameter("query");
        String genre = request.getParameter("genre");
        List<Movie> movieList;

        try {
            if (query != null && !query.trim().isEmpty()) {
                movieList = movieDAO.searchMovies(query);
            } else if (genre != null && !genre.trim().isEmpty() && !genre.equalsIgnoreCase("All")) {
                movieList = movieDAO.getMoviesByGenre(genre);
            } else {
                movieList = movieDAO.getAllMovies();
            }

            request.setAttribute("movieList", movieList);
            RequestDispatcher dispatcher = request.getRequestDispatcher("/jsp/movielist.jsp");
            dispatcher.forward(request, response);
        } catch (Exception e) {
            request.setAttribute("errorMessage", "Error retrieving movies: " + e.getMessage());
            request.getRequestDispatcher("/jsp/error.jsp").forward(request, response);
        }
    }
}
