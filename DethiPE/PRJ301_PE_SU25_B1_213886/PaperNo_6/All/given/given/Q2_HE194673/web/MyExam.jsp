<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<form action="caculate" method="POST">
    Enter coefficient: 
    <input type="text" name="str1" > kcal/kg/day
    <br><br>
    Enter weight: 
    <input type="text" name="str2" > kg
    <br><br>
    <input type="submit" value="TDEE">
    <td colspan="2" style="text-align:center;">
    <c:if test="${not empty error}">
        <p>${error}</p>
    </c:if>
</td>
</form>
<table border="1" cellpadding="5">
    Total Daily Energy Expenditure(TDEE):
    <tr>
        <th>Coefficient</th>
        <th>Weight</th>
        <th>TDEE</th>
        <th>Conclude</th>
    </tr>
    <c:forEach var="row" items="${history}">
        <tr>
            <td>${row[0]}</td>
            <td>${row[1]}</td>
            <td>${row[2]}</td>
            <td>${row[3]}</td>
        </tr>
    </c:forEach>
</table>