/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package servlets;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.util.List;
import models.CartItem;
import models.Product;
import models.ShoppingCart;

/**
 *
 * @author PC
 */
public class ViewCartServlet extends HttpServlet {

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
            out.println("<title>Servlet ViewCartServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet ViewCartServlet at " + request.getContextPath() + "</h1>");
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
         response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        HttpSession session = request.getSession(false);

        ShoppingCart cart = null;
        if (session != null) {
            cart = (ShoppingCart) session.getAttribute("cart");
        }

        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<title>Giỏ hàng</title>");
        out.println("</head>");
        out.println("<body>");
        out.println("<h2>Giỏ hàng của bạn</h2>");

        if (cart == null || cart.getItems().isEmpty()) {
            out.println("<p>Không có sản phẩm nào trong giỏ hàng.</p>");
        } else {
            List<CartItem> items = cart.getItems();

            out.println("<table border='1' cellpadding='10'>");
            out.println("<tr>");
            out.println("<th>ID</th>");
            out.println("<th>Tên Sản Phẩm</th>");
            out.println("<th>Giá tiền</th>");
            out.println("<th>Số lượng</th>");
            out.println("<th>Thành tiền</th>");
            out.println("</tr>");

            for (CartItem item : items) {
                Product p = item.getProduct();
                out.println("<tr>");
                out.println("<td>" + p.getId() + "</td>");
                out.println("<td>" + p.getName() + "</td>");
                out.println("<td>" + String.format("%,.0f", p.getPrice()) + "₫</td>");
                out.println("<td>" + item.getQuantity() + "</td>");
                out.println("<td>" + String.format("%,.0f", item.getTotalPrice()) + "₫</td>");
                out.println("</tr>");
            }

            out.println("<tr>");
            out.println("<td colspan='4' style='text-align:right'><strong>Tổng cộng:</strong></td>");
            out.println("<td><strong>" + String.format("%,.0f", cart.getTotal()) + "₫</strong></td>");
            out.println("</tr>");
            out.println("</table>");
        }

        out.println("<p><a href='welcome.jsp'>BACK</a></p>");
        out.println("</body>");
        out.println("</html>");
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
               doGet(request, response);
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
