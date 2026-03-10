<%-- 
    Document   : welcome
    Created on : Jun 16, 2025, 8:20:24 AM
    Author     : PC
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="models.Product" %>
<%@ page import="services.ProductService" %>

<%
    if (session.getAttribute("user") == null) {
        response.sendRedirect("index.jsp");
        return;
    }
     String user = (String) session.getAttribute("user");
%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Welcome</title>
    </head>
    <body>

        <h1>Welcome, <%= user %>!</h1>
        <br></br>
        <h2>Danh sách sản phẩm</h2>
        <table border="1" cellpadding="5" cellspacing="0">
            <tr>
                <th>ID</th>
                <th>Tên sản phẩm</th>
                <th>Giá</th>
                <th>Hành động</th>
            </tr>
            <%
                List<Product> products = ProductService.getProducts();
                for (Product p : products) {
            %>
            <tr>
                <td><%= p.getId() %></td>
                <td><%= p.getName() %></td>
                <td><%= p.getPrice() %> VND</td>

                <td><a href="CartServlet?id=<%= p.getId() %>">Thêm vào giỏ</a></td>

            </tr>
            <% } %>
        </table>
        <br>
        <a href="ViewCartServlet">GIỎ HÀNG</a><br>
        <a href="LogoutServlet">LOG OUT</a>
    </body>
</html>
