
package controller;

import dao.TVSeriesDAO;
import model.TVSeries;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

@WebServlet("/series")
@SuppressWarnings("serial")
public class TVSeriesController extends HttpServlet {
    private TVSeriesDAO tvSeriesDAO;

    @Override
    public void init() throws ServletException {
        tvSeriesDAO = new TVSeriesDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("role") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        try {
            List<TVSeries> seriesList = tvSeriesDAO.getAllSeries();
            request.setAttribute("seriesList", seriesList);
            RequestDispatcher dispatcher = request.getRequestDispatcher("/jsp/tvSeries.jsp");
            dispatcher.forward(request, response);
        } catch (Exception e) {
            request.setAttribute("errorMessage", "Error retrieving TV series: " + e.getMessage());
            request.getRequestDispatcher("/jsp/error.jsp").forward(request, response);
        }
    }
}