<%-- 
    Document   : update
    Created on : 7 thg 5, 2025, 08:41:47
    Author     : thieu
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Update Coach</title>
    </head>
    <body>
        <h1>UPDATE COACH</h1>
        <form action="update" method="POST">
            Coach Code:
            <select name="coachID" onchange="this.form.submit()">
                <option value="all">All Coach codes</option>
                <c:forEach items="${coaches}" var="c">
                    <option value="${c.coachID}" ${c.coachID eq selectedCoach.coachID ? 'selected' : ''}>${c.coachID}</option>
                </c:forEach>
            </select>

            Coach Name:
            <input type="text" name="coachName" value="${selectedCoach.coachName}"><br/>

            Year of experience:
            <input type="number" name="experienceYear" value="${selectedCoach.experienceYear}"><br/>

            Gender:
            <input type="radio" name="gender" value="1" ${selectedCoach.gender ? 'checked' : ''}>Male
            <input type="radio" name="gender" value="0" ${!selectedCoach.gender ? 'checked' : ''}>Female<br/>

            Position:
            <select name="positionID">
                <option value="all">All Positions</option>
                <c:forEach items="${positions}" var="p">
                    <option value="${p.positionID}" ${p.positionID eq selectedCoach.position.positionID ? 'selected' : ''}>${p.positionName}</option>
                </c:forEach>
            </select>

            <input type="submit" name="action" value="UPDATE">
        </form>

    <c:if test="${not empty message}">
        <p style="color: green">${message}</p>
    </c:if>
</body>
</html>
