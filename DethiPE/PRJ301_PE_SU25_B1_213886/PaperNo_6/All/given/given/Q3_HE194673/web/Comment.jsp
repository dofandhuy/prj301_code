<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<form action="comment" method="POST">
    Account: 
    <select name="account">
        <c:forEach var="s" items="${account}">
            <option value="${s.Account}">${s.Account}</option>
        </c:forEach>
    </select>
    <br><br>
    Password: 
    <input type="text" name="str1" > 
    <br><br>
    Your Comment: 
    <input type="text" name="str2" > 
    <br><br>
    <input type="submit" value="COMMENT">
    <td colspan="2" style="text-align:center;">
        <c:if test="${not empty error}">
            <p>${error}</p>
        </c:if>
    </td>
</form>
<table border="1" cellpadding="5">
    Lists of comments:
    <tr>
        <th>Comment</th>
        <th>Account</th>
        <th>Comment Date</th>

    </tr>
    <c:forEach var="row" items="${history}">
        <tr>
            <td>${row[0]}</td>
            <td>${row[1]}</td>
            <td>${row[2]}</td>

        </tr>
    </c:forEach>
</table>