<%-- 
    Document   : viewcart
    Created on : Jun 18, 2025, 10:55:10 PM
    Author     : Acer
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="models.CartItem"%>
<%@page import="models.ShoppingCart"%>
<%@page import="java.util.List"%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Giỏ hàng</title>
    </head>
    <body>
        <h2>Giỏ hàng của bạn</h2>
        <%
            ShoppingCart cart = (ShoppingCart) session.getAttribute("cart");
            if (cart == null || cart.getItems().isEmpty()) {
        %>
            <p>Giỏ hàng trống!</p>
        <%
            } else {
        %>
            <table border="1" cellpadding="5" cellspacing="0">
                <tr>
                    <th>Sản phẩm</th>
                    <th>Số lượng</th>
                    <th>Đơn giá</th>
                    <th>Thành tiền</th>
                    <th>Hành động</th>
                </tr>
                <%
                    double total = 0;
                    for (CartItem item : cart.getItems()) {
                        double itemTotal = item.getTotalPrice();
                        total += itemTotal;
                %>
                <tr>
                    <td><%= item.getProduct().getName() %></td>
                    <td><%= item.getQuantity() %></td>
                    <td><%= item.getProduct().getPrice() %> VND</td>
                    <td><%= itemTotal %> VND</td>
                    <td><a href="cart?action=remove&id=<%= item.getProduct().getId() %>">Xóa</a></td>
                </tr>
                <%
                    }
                %>
                <tr>
                    <td colspan="3" align="right"><strong>Tổng cộng:</strong></td>
                    <td><strong><%= total %> VND</strong></td>
                    <td></td>
                </tr>
            </table>
        <%
            }
        %>
        <br>
        <a href="welcome.jsp">Quay lại trang sản phẩm</a> |<br>
        <a href="logout">Đăng xuất</a>
    </body>
</html>
