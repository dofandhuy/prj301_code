<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<form action="MyExamServlet" method="POST">
    Enter integer number 1: 
    <input type="text" name="str1" value="${str1}">
    <br><br>
    Enter integer number 2:
    <input type="text" name="str2" value="${str2}">
    <br><br>
    Enter integer number 3: 
    <input type="text" name="str3" value="${str3}">
    <br><br>
    <input type="submit" value="EXECUTE LCM">    <p>${error}</p>
    
    <td><label>Result:</label></td>
    <td><input type="text" name="result" value="${result}" readonly /></td>
</form>

<br>
<table border="1" cellpadding="5">
    <tr>
        <th>Number 1</th>
        <th>Number 2</th>
        <th>Number 3</th>
        <th>Result</th>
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