/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Admin
 */
public class CaculateServlet extends HttpServlet {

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
            out.println("<title>Servlet CaculateServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet CaculateServlet at " + request.getContextPath() + "</h1>");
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

        String error = "";

        String result = "";
        HttpSession session = request.getSession();
        List<String[]> history = (List<String[]>) session.getAttribute("history");
        if (history == null) {
            history = new ArrayList<>();
            session.setAttribute("history", history);
        }
        String a = request.getParameter("str1");
        String b = request.getParameter("str2");
        try {

            if (a == null || b == null || a.isEmpty() || b.isEmpty()) {
                error = "Coeficient/Weight must be an integer >=10";
            } else {
                // Check duplicate
                boolean isDuplicate = false;
                for (String[] entry : history) {
                    if (entry[0].equals(a) && entry[1].equals(b)) {
                        isDuplicate = true;
                        break;
                    }
                }

                if (isDuplicate) {
                    error = "This input already exists in history";
                } else {
                    int a1 = Integer.parseInt(a);
                    int b1 = Integer.parseInt(b);
                    double TDEE = a1 * b1;
                    if (a1 < 29) {
                        result = "Sedentary";
                    } else if (a1 < 33 && a1 >= 29) {
                        result = "Light Exercise";
                    } else if (a1 < 37 && a1 >= 33) {
                        result = "Moderate exercise";
                    } else if (a1 >= 37) {
                        result = "Heavy exercise";
                    }

                    // Lưu vào history
                    String[] record = {a, b, String.valueOf(TDEE), result};
                    history.add(record);
                }
            }
        } catch (NumberFormatException e) {
            error = "Coeficient/Weight must be an integer >=10";
        }
        request.setAttribute("str1", a);
        request.setAttribute("str2", b);
        request.setAttribute("error", error);
        request.setAttribute("history", history);

        request.getRequestDispatcher("MyExam.jsp").forward(request, response);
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
