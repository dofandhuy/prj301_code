<%-- 
    Document   : MyExam
    Created on : Jul 4, 2025, 1:48:49 PM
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
       <form action="count" method="POST">
             Enter an integer n: 
            <input type="text" name="n" value="${n}">
            <br><br>
             Result:
            <input type="text"  value="${result}" readonly>
            <br><br>
            <input type="submit" value="COUNT">
            <td style="font-style: italic;font-weight: bold;">${errorMessage}</td>
        </form>
    </body>
</html>
