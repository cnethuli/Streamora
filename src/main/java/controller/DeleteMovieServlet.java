package controller;

import dao.MovieDAO;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/deleteMovie")
@SuppressWarnings("serial")
public class DeleteMovieServlet extends HttpServlet {
    private MovieDAO movieDAO;

    public void init() {
        movieDAO = new MovieDAO();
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
            movieDAO.deleteMovie(id);
            response.sendRedirect(request.getContextPath() + "/movielist");
        } catch (NumberFormatException e) {
            response.sendRedirect(request.getContextPath() + "/movielist");
        }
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
            movieDAO.deleteMovie(id);
            response.sendRedirect(request.getContextPath() + "/movielist");
        } catch (NumberFormatException e) {
            response.sendRedirect(request.getContextPath() + "/movielist");
        }
    }
}