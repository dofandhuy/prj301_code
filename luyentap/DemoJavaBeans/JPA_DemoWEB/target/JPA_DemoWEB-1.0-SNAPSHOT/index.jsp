<%-- 
    Document   : index
    Created on : Jun 25, 2025, 4:30:19 PM
    Author     : Admin
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <h1>Student List</h1>
        <table border="1">
            <tr> 
                <td>ID</td>
                <td>NAME</td>
                <td>AGE</td>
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
