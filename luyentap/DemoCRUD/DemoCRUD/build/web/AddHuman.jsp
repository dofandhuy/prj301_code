<%-- 
    Document   : AddHuman
    Created on : May 26, 2025, 9:23:05 PM
    Author     : Ngoc Huy
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Add New Human</title>
</head>
<body>
    <h2>Add New Human</h2>
    <form action="AddHumanServlet" method="post">
        <label for="humanname">Name:</label>
        <input type="text" name="humanname" required><br><br>

        <label for="humandob">Date of Birth:</label>
        <input type="date" name="humandob" required><br><br>

        <label for="humangender">Gender:</label>
        <select name="humangender">
            <option value="Male">Male</option>
            <option value="Female">Female</option>
        </select><br><br>

        <label for="typeid">Type:</label>
        <select name="typeid">
            <option value="1">Student</option>
            <option value="2">Teacher</option>
            <option value="3">Engineer</option>
            <option value="4">Doctor</option>
        </select><br><br>

        <input type="submit" value="Add Human">
    </form>
</body>
</html>
