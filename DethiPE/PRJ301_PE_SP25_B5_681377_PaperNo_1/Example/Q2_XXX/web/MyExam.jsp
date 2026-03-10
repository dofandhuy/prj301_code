<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
    <head>
        <title>MyExam</title>
    </head>
    <body>
        <form action="myexam" method="post">
            <table>
                <tr>
                    <td><label>Enter a string(str):</label></td>
                    <td><input type="text" name="str" value="${str}" /></td>
                </tr>
                <tr>
                    <td><label>Result:</label></td>
                    <td><input type="text" name="result" value="${result}" readonly /></td>
                </tr>
                <tr>
                    <td colspan="1" style="text-align:center;">
                        <input type="submit" name="action" value="MIN WORD" />
                        <input type="submit" name="action" value="SORT" />
                    </td>
                    <td colspan="2" style="text-align:center;">
                        <c:if test="${not empty error}">
                            <p style="color:red;">${error}</p>
                        </c:if>
                    </td>
                </tr>
            </table>
        </form>

        <br>
        <table border="1" cellpadding="5">
            <tr>
                <th>String str</th>
                <th>Result</th>
            </tr>
            <c:forEach var="row" items="${history}">
                <tr>
                    <td>${row[0]}</td>
                    <td>${row[1]}</td>
                </tr>
            </c:forEach>
        </table>
    </body>
</html>
