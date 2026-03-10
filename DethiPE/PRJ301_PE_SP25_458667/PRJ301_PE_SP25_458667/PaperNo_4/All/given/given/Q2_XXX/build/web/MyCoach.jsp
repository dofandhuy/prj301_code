<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.*, model.Coach" %>
<%
    List<Coach> coachList = (List<Coach>) request.getAttribute("coachList");
    String msg = (String) request.getAttribute("msg");
%>
<html>
<head><title>My Coach Page</title></head>
<body>
    <form action="add" method="post">
        <p>Enter coach code: <input type="text" name="code" required /></p>
        <p>Enter coach name: <input type="text" name="name" required /></p>
        <p>Choose a position:
            <input type="radio" name="position" value="Goalkeeper" required />Goalkeeper
            <input type="radio" name="position" value="Fitness" />Fitness
            <input type="radio" name="position" value="Head" />Head
        </p>
        <p>Enter years of experience: <input type="text" name="exp" required /></p>
        <input type="submit" value="ADD" />
    </form>

    <p style="color:red;"><%= (msg != null) ? msg : "" %></p>

    <table border="1">
        <tr>
            <th>Coach code</th>
            <th>Coach name</th>
            <th>Position</th>
            <th>Years of experience</th>
        </tr>
        <%
            if (coachList != null) {
                for (Coach c : coachList) {
        %>
        <tr>
            <td><%= c.getCode() %></td>
            <td><%= c.getName() %></td>
            <td><%= c.getPosition() %></td>
            <td><%= c.getExperience() %></td>
        </tr>
        <%
                }
            }
        %>
    </table>
</body>
</html>
