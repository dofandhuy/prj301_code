/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package control;

import dao.DAO;
import entity.Account;
import entity.Bill;
import entity.Cart;
import entity.Item;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

/**
 *
 * @author Admin
 */
@WebServlet(name = "BuyControl", urlPatterns = {"/buy"})
public class BuyControl extends HttpServlet {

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
            out.println("<title>Servlet BuyControl</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet BuyControl at " + request.getContextPath() + "</h1>");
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
        doPost(request, response);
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
        // Kiểm tra session
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("acc") == null) {
            response.sendRedirect("Login.jsp");
            return;
        }

        Cart cart = (Cart) session.getAttribute("cart");
        Account acc = (Account) session.getAttribute("acc");

        // Giỏ hàng rỗng
        if (cart == null || cart.getItems().isEmpty()) {
            request.setAttribute("message", "Giỏ hàng trống. Vui lòng thêm sản phẩm trước khi thanh toán.");
            request.getRequestDispatcher("Cart.jsp").forward(request, response);
            return;
        }

        // Lấy địa chỉ và số điện thoại
        String address = (String) session.getAttribute("order_address");
        String phoneStr = (String) session.getAttribute("order_phone");

        // Kiểm tra địa chỉ
        if (address == null || address.trim().isEmpty() || phoneStr == null || phoneStr.trim().isEmpty()) {
            session.setAttribute("error", "Bạn cần cập nhật địa chỉ trước khi thanh toán");
            response.sendRedirect("myaccount.jsp?tab=address");
            return;
        }

        // Validate số điện thoại
        int phone;
        try {
            phone = Integer.parseInt(phoneStr);
        } catch (NumberFormatException e) {
            session.setAttribute("error", "Số điện thoại không hợp lệ");
            response.sendRedirect("myaccount.jsp?tab=address");
            return;
        }

        // Tạo bill
        String payment = "COD";
        DAO dao = new DAO();
        Bill bill = new Bill(0, acc, (float) cart.getTotalMoney(), payment, address,
                new java.sql.Date(System.currentTimeMillis()), phone);

        int billId = dao.insertBill(bill);

        // Thêm chi tiết hóa đơn
        for (Item item : cart.getItems()) {
            dao.insertBillDetail(billId, item);
        }

        // Xóa giỏ hàng DB và session
        dao.clearCart(acc.getId());
        session.removeAttribute("cart");

        // Thông báo thành công
        request.setAttribute("success", "Đơn hàng của bạn đã được đặt thành công!");
        request.getRequestDispatcher("order-success.jsp").forward(request, response);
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
