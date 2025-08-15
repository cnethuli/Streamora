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

@WebServlet("/addMovie")
@SuppressWarnings("serial")
public class AddMovieServlet extends HttpServlet {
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
        request.getRequestDispatcher("jsp/addMovie.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || !"contentManager".equals(session.getAttribute("role"))) {
            response.sendRedirect(request.getContextPath() + "/jsp/accessDenied.jsp");
            return;
        }

        String title = request.getParameter("title");
        String description = request.getParameter("description");
        String videoUrl = request.getParameter("videoUrl");
        String genre = request.getParameter("genre");

        try {
            Movie movie = new Movie();
            movie.setTitle(title);
            movie.setDescription(description);
            movie.setVideoUrl(videoUrl);
            movie.setGenre(genre);

            movieDAO.addMovie(movie);
            response.sendRedirect(request.getContextPath() + "/movielist");
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("errorMessage", "Error adding movie: " + e.getMessage());
            request.getRequestDispatcher("jsp/addMovie.jsp").forward(request, response);
        }
    }
}