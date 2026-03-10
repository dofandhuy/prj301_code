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
public class MyExamServlet extends HttpServlet {

    private int LCM(int a, int b) {
        int a1 = a;
        int b1 = b;
        while (a != b) {
            if (a > b) {
                b = b + b1;
            } else {
                a = a + a1;
            }
        }
        return a;
    }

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
            out.println("<title>Servlet MyExamServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet MyExamServlet at " + request.getContextPath() + "</h1>");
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

        int result = 0;
        HttpSession session = request.getSession();
        List<String[]> history = (List<String[]>) session.getAttribute("history");
        if (history == null) {
            history = new ArrayList<>();
            session.setAttribute("history", history);
        }
        String a = request.getParameter("str1");
        String b = request.getParameter("str2");
        String c = request.getParameter("str3");
        try {

            if (a == null || b == null || c == null || a.isEmpty() || b.isEmpty() || c.isEmpty()) {
                error = "You must input integers for a, b, and c";
            } else {
                // Check duplicate
                boolean isDuplicate = false;
                for (String[] entry : history) {
                    if (entry[0].equals(a) && entry[1].equals(b) && entry[2].equals(c)) {
                        isDuplicate = true;
                        break;
                    }
                }

                if (isDuplicate) {
                    error = "This input already exists in history";
                } else {
                    int a1 = Integer.parseInt(a);
                    int b1 = Integer.parseInt(b);
                    int c1 = Integer.parseInt(c);

                    result = LCM(LCM(a1, b1), c1);

                    // Lưu vào history
                    String[] record = {a, b, c, String.valueOf(result)};
                    history.add(record);
                }
            }
            }catch (NumberFormatException e) {
            error = "You must input valid integers for a, b, and c";
        }
            request.setAttribute("str1", a);
            request.setAttribute("str2", b);
            request.setAttribute("str3", c);
            request.setAttribute("result", result);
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
        public String getServletInfo
        
            () {
        return "Short description";
        }// </editor-fold>

    }
