/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package Controller;

import DAO.DAO;
import Entity.Instructors;
import Entity.Subjects;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.sql.Date;

/**
 *
 * @author Admin
 */
public class AddController extends HttpServlet {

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
            out.println("<title>Servlet AddController</title>");            
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet AddController at " + request.getContextPath() + "</h1>");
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
       String code = request.getParameter("code");
        String name = request.getParameter("name");
        String dob = request.getParameter("dob");
        String gender = request.getParameter("gender");
        String subjectID = request.getParameter("subject");

        if (code == null || name == null || dob == null || gender == null || subjectID == null ||
            code.isEmpty() || name.isEmpty() || dob.isEmpty()) {

            // load lại list để hiển thị
            DAO dao = new DAO();
            request.setAttribute("instructors", dao.getAllInstructors());
            request.setAttribute("subjects", dao.getAllSubject());
            request.getRequestDispatcher("AddInstructors.jsp").forward(request, response);
            return;
        }

        try {
            Instructors i = new Instructors();
            i.setInstructorID(code);
            i.setInstructorName(name);
            i.setBirthDate(Date.valueOf(dob));
            i.setGender(gender.equals("male"));

            Subjects s = new Subjects();
            s.setSubjectID(Integer.parseInt(subjectID));
            i.setSubjects(s);

            DAO dao = new DAO();
            dao.addInstructor(i);

            // load lại danh sách
            request.setAttribute("instructors", dao.getAllInstructors());
            request.setAttribute("subjects", dao.getAllSubject());
            request.getRequestDispatcher("AddInstructors.jsp").forward(request, response);

        } catch (Exception ex) {
            request.setAttribute("error", "Error: " + ex.getMessage());
            DAO dao = new DAO();
            request.setAttribute("instructors", dao.getAllInstructors());
            request.setAttribute("subjects", dao.getAllSubject());
            request.getRequestDispatcher("AddInstructors.jsp").forward(request, response);
        }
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
        processRequest(request, response);
        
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
