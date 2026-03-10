/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */

package controller;

import dal.CoachDAO;
import dal.PositionDAO;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Coach;
import model.Position;

/**
 *
 * @author thieu
 */
@WebServlet(name="UpdateServlet", urlPatterns={"/update"})
public class UpdateServlet extends HttpServlet {
   
    /** 
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code> methods.
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        
        CoachDAO cd = new CoachDAO();
        PositionDAO pd = new PositionDAO();
        
        
        request.setAttribute("coaches", cd.getAllCoaches());
        request.setAttribute("positions", pd.getCoachPositions());
        
        String coachID = request.getParameter("coachID");
        String action = request.getParameter("action");
        
        if (coachID != null && !coachID.equals("all")) {
            Coach selectedCoach = cd.getCoachByID(coachID);
            request.setAttribute("selectedCoach", selectedCoach);
        }
        
        if (action != null && action.equals("UPDATE")) {
            
            Coach c = new Coach();
            c.setCoachID(coachID);
            c.setCoachName(request.getParameter("coachName"));
            c.setGender(request.getParameter("gender").equals("1"));
            c.setExperienceYear(Integer.parseInt(request.getParameter("experienceYear")));
            
            Position p = new Position();
            p.setPositionID(Integer.parseInt(request.getParameter("positionID")));
            c.setPosition(p);
            
            cd.updateCoach(c);
            request.setAttribute("message", "Update successfully!");
            request.setAttribute("selectedCoach", c);
        }
        
        request.getRequestDispatcher("update.jsp").forward(request, response);
    } 

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /** 
     * Handles the HTTP <code>GET</code> method.
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {
        processRequest(request, response);
    } 

    /** 
     * Handles the HTTP <code>POST</code> method.
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {
        processRequest(request, response);
    }

    /** 
     * Returns a short description of the servlet.
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
