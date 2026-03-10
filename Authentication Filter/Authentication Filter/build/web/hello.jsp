<%-- 
    Document   : hello
    Created on : Jul 16, 2025, 4:49:10 PM
    Author     : Tran Trung Dung
--%>
 <%
                String username = (String) session.getAttribute("user");
                %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <h1>Hello <%out.print(username);%></h1>
    </body>
</html>
