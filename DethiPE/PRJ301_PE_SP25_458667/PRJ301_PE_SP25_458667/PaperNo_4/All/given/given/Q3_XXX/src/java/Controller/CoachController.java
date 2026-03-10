package Controller;

import DAO.CoachDAO;
import entity.Coach;
import entity.Position;
import java.io.IOException;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/filter")
public class CoachController extends HttpServlet {
    private CoachDAO coachDAO;
    
    public void init() {
        coachDAO = new CoachDAO();
    }
    
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        try {
            List<Position> positions = coachDAO.getPositionsByType(2);
            request.setAttribute("positions", positions);
            
            List<Coach> coaches = coachDAO.getAllCoaches();
            request.setAttribute("coaches", coaches);
            
            request.getRequestDispatcher("/filter.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        String action = request.getParameter("action");
        
        try {
            if ("filter".equals(action)) {
                String positionId = request.getParameter("positionId");
                List<Coach> coaches;
                
                if ("all".equals(positionId)) {
                    coaches = coachDAO.getAllCoaches();
                } else {
                    coaches = coachDAO.getCoachesByPosition(positionId);
                }
                
                request.setAttribute("coaches", coaches);
                request.getRequestDispatcher("/filter.jsp").forward(request, response);
            } 
            else if ("sort".equals(action)) {
                List<Coach> coaches = coachDAO.getCoachesSorted();
                request.setAttribute("coaches", coaches);
                request.getRequestDispatcher("/filter.jsp").forward(request, response);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}