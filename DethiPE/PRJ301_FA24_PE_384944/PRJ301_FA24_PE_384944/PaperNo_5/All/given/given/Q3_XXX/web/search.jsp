<%@ page contentType="text/html" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<form action="search" method="get">
    <label>Choose an option:</label>
    <select name="cid">
        <option value="">--All--</option>
        <option value="1" ${cid == 1 ? "selected" : ""}>Length of string</option>
        <option value="2" ${cid == 2 ? "selected" : ""}>Vowel characters</option>
        <option value="3" ${cid == 3 ? "selected" : ""}>Consonant characters</option>
    </select>

    <button type="submit" name="action" value="filter">Filter</button>
    <br></br>
    <label>Enter a String:</label>
    <input type="text" name="keyword" value="${keyword != null ? keyword : ''}"/>
    <button type="submit" name="action" value="search">Search</button>
</form>
<p>Result of Filter/Search</p>
<table border="1">
    <tr>
        <th>ID</th>
        <th>Input String</th>
        <th>Option</th>
        <th>Result</th>
    </tr>
    <c:forEach var="e" items="${resultList}">
        <tr>
            <td>${e.exeID}</td>
            <td>${e.inputString}</td>
            <td>${e.type.typename}</td>
            <td>${e.result}</td>
        </tr>
    </c:forEach>
</table>