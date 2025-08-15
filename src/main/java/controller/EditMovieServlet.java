package controller;

import dao.MovieDAO;
import model.Movie;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/editMovie")
@SuppressWarnings("serial")
public class EditMovieServlet extends HttpServlet {
    private MovieDAO movieDAO;

    public void init() {
        movieDAO = new MovieDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || !"contentManager".equals(session.getAttribute("role"))) {
            response.sendRedirect(request.getContextPath() + "/jsp/accessDenied.jsp");
            return;
        }

        try {
            int id = Integer.parseInt(request.getParameter("id"));
            Movie movie = movieDAO.getMovieById(id);
            if (movie == null) {
                request.setAttribute("errorMessage", "Movie not found.");
                response.sendRedirect(request.getContextPath() + "/movielist");
                return;
            }
            request.setAttribute("movie", movie);
            request.getRequestDispatcher("jsp/editMovie.jsp").forward(request, response);
        } catch (NumberFormatException e) {
            response.sendRedirect(request.getContextPath() + "/movielist");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || !"contentManager".equals(session.getAttribute("role"))) {
            response.sendRedirect(request.getContextPath() + "/jsp/accessDenied.jsp");
            return;
        }

        try {
            int id = Integer.parseInt(request.getParameter("id"));
            String title = request.getParameter("title");
            String description = request.getParameter("description");
            String genre = request.getParameter("genre");
            String videoUrl = request.getParameter("videoUrl");

            Movie movie = new Movie();
            movie.setId(id);
            movie.setTitle(title);
            movie.setDescription(description);
            movie.setGenre(genre);
            movie.setVideoUrl(videoUrl);

            movieDAO.updateMovie(movie);
            response.sendRedirect(request.getContextPath() + "/movielist");
        } catch (NumberFormatException e) {
            response.sendRedirect(request.getContextPath() + "/movielist");
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("errorMessage", "Error updating movie: " + e.getMessage());
            request.getRequestDispatcher("jsp/editMovie.jsp").forward(request, response);
        }
    }
}