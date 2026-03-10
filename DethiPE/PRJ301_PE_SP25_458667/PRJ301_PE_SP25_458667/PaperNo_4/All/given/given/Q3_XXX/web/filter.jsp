<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Coach Filter</title>
</head>
<body>
    <h1>Show Coach Page</h1>
    
    <form method="post" action="/filter">
        <input type="hidden" name="action" value="filter">
        <label>Choose an option:</label>
        <input type="radio" name="positionId" value="all" checked> All positions<br>
        
        <c:forEach items="${positions}" var="position">
            <input type="radio" name="positionId" value="${position.positionID}">
            ${position.positionName}<br>
        </c:forEach>
        
        <button type="submit">Apply Filter</button>
    </form>
    
    <table border="1">
        <tr>
            <th>CoachID</th>
            <th>CoachName</th>
            <th>ExperienceYear</th>
            <th>Position</th>
        </tr>
        <c:forEach items="${coaches}" var="coach">
        <tr>
            <td>${coach.coachID}</td>
            <td>${coach.coachName}</td>
            <td>${coach.experienceYear}</td>
            <td>${coach.positionName}</td>
        </tr>
        </c:forEach>
    </table>
    
    <form method="post" action="/filter">
        <input type="hidden" name="action" value="sort">
        <button type="submit">SORT</button>
    </form>
</body>
</html>