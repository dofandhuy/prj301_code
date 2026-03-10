<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
    <head><title>Instructors</title></head>
    <body>
        <form action="show" method="get">
            List of Subjects:
            <select name="subid" onchange="this.form.submit()">
                <option value="all">All subjects</option>
                <c:forEach var="s" items="${subjects}">
                    <option value="${s.sid}" <c:if test="${s.sid == subid}">selected</c:if>>
                        ${s.sname}
                    </option>
                </c:forEach>
            </select>
        </form>

        <h3>List of Instructors:</h3>
        <table border="1">
            <tr>
                <th>Code</th><th>Name</th><th>Date of birth</th><th>Gender</th><th>Subject</th><th>Select</th>
            </tr>
            <c:forEach var="i" items="${instructors}">
                <tr>
                    <td>${i.inID}</td>
                    <td>${i.inName}</td>
                    <td>${i.inDate}</td>
                    <td>${i.inGender ? "Male" : "Female"}</td>
                    <td>${i.subject.sname}</td>
                    <td><a href="show?subid=${subid}&code=${i.inID}">Select</a></td>
                </tr>
            </c:forEach>
        </table>

        <h3>Detail information:</h3>
        <form>
            Code: <input type="text" name="code" value="${selected != null ? selected.inID : ''}" readonly>
            Name: <input type="text" name="name" value="${selected != null ? selected.inName : ''}" readonly>
            <br>
            Date of birth: <input type="text" name="dob" value="${selected != null ? selected.inDate : ''}" readonly>
            Gender:
            <input type="radio" name="gender" value="male" ${selected != null && selected.inGender ? "checked" : ""} disabled> Male
            <input type="radio" name="gender" value="female" ${selected != null && !selected.inGender ? "checked" : ""} disabled> Female
            <br>
            Subject: <input type="text" name="subject" value="${selected != null ? selected.subject.sname : ''}" readonly>
        </form>
    </body>
</html>
