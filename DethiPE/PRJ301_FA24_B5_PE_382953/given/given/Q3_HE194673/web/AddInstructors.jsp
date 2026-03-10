<%@ page import="java.util.*" %>
<%@ page import="Entity.Instructors" %>
<%@ page import="Entity.Subjects" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
    <body>

        <h2>List of Instructors:</h2>
        <table border="1">
            <tr><th>Code</th><th>Name</th><th>Date of Birth</th><th>Gender</th><th>Subject</th></tr>

            <c:forEach var="i" items="${instructors}">
                <tr>
                    <td>${i.instructorID}</td>
                    <td>${i.instructorName}</td>
                    <td>${i.birthDate}</td>
                    <td>${i.gender ? 'Male' : 'Female'}</td>
                    <td>${i.subjects.subjectName}</td>
                </tr>
            </c:forEach>
        </table>

        <h3>Detail Information</h3>
        <form method="GET" action="add">
            Code: <input type="text" name="code"       /> 
            Name: <input type="text" name="name" /><br/>
            Date of birth: <input type="text" name="dob" placeholder="yyyy-mm-dd" />
            Gender: <input type="radio" name="gender" value="male" /> Male
            <input type="radio" name="gender" value="female" /> Female<br/>
            Subject:
            <select name="subject">
                <c:forEach var="s" items="${subjects}">
                    <option value="${s.subjectID}">${s.subjectName}</option>
                </c:forEach>
            </select>
            <input type="submit" value="CREATE" />
        </form>

        <c:if test="${not empty error}">
            <p style="color:red;">${error}</p>
        </c:if>

    </body>
</html>