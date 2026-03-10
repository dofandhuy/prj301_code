<%-- 
    Document   : index
    Created on : May 8, 2025, 9:28:33 AM
    Author     : TienTD17
--%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <form action="student" method="post">
            <table>
                <tr>
                    <td>ID:</td>
                    <td><input type="text" name="id" value="" readonly></td>
                </tr>
                <tr>
                    <td>Name:</td>
                    <td><input type="text" name="name" value=""></td>
                </tr>
                <tr>
                    <td>Age:</td>
                    <td><input type="text" name="age" value=""></td>
                </tr>
                <tr>
                    <td><input type="submit" name="add" value="ADD"></td>
                    <td></td>
                </tr>
            </table>
        </form>
        <h2>Student List:</h2>
        <table border="1"> 
            <tr>
                <td>ID</td>
                <td>Name</td>
                <td>Age</td>
            </tr>
            <c:forEach var="s" items="${data}">
                <tr>
                    <td>${s.id}</td>
                    <td>${s.name}</td>
                    <td>${s.age}</td>
                </tr>
            </c:forEach>
        </table>
    </body>
</html>
