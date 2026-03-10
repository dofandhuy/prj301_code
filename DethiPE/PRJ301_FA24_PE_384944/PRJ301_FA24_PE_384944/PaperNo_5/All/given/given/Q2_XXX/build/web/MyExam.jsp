<%-- 
    Document   : MyExam
    Created on : Jul 4, 2025, 9:24:26 AM
    Author     : Admin
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <form action="exe" method="POST">
            Enter a string(str): 
            <input type="text" name="str" value="${str}">
            <br><br>
            Choose an options:
            <select name="option">
                <option value="Consonant character">Consonant character</option>
                <option value="Length of string">Length of string</option>
            </select>
            <br><br>
            Result: 
            <input type="text" name="str" value="${result}" readonly>
            <br><br>
            <input type="submit" value="EXECUTE">
            <td style="font-style: italic;font-weight: bold;">${errorMessage}</td>
        </form>
   <table border="1">
    <tr><th>Input</th><th>Option</th><th>Result</th></tr>
    
    <c:forEach var="item" items="${sessionScope.history}">
        <tr>
            <td>${item[0]}</td>
            <td>${item[1]}</td>
            <td>${item[2]}</td>
        </tr>
    </c:forEach>
</table>
</body>
</html>
