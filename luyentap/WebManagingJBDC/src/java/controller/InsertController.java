/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import dal.DBContext;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.Date;
import model.Human;
import model.HumanType;

/**
 *
 * @author Admin
 */
@WebServlet(name = "InsertController", urlPatterns = {"/Insert"})
public class InsertController extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet InsertController</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet InsertController at " + request.getContextPath() + "</h1>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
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
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
           try {
        request.setCharacterEncoding("UTF-8");

        String name = request.getParameter("name");
        String dobStr = request.getParameter("dob");
        String gender = request.getParameter("gender");
        String typeStr = request.getParameter("type");

        System.out.println("InsertController.doPost - Received parameters:");
        System.out.println("name = " + name);
        System.out.println("dob = " + dobStr);
        System.out.println("gender = " + gender);
        System.out.println("type = " + typeStr);

        if (name == null || dobStr == null || gender == null || typeStr == null) {
            throw new Exception("Missing form parameters!");
        }

        java.sql.Date dob = java.sql.Date.valueOf(dobStr);
        int typeId = Integer.parseInt(typeStr);

        Human h = new Human();
        h.setName(name);
        h.setDob(dob);
        h.setGender(gender);

        HumanType ht = new HumanType();
        ht.setTypeiD(typeId);
        h.setType(ht);

        DBContext db = new DBContext();
        db.insertHuman(h);

        request.setAttribute("message", "Insert successfully");
        request.getRequestDispatcher("List").forward(request, response);

    } catch (Exception e) {
        e.printStackTrace();
        response.getWriter().println("Error: " + e.getMessage());
    }
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
