<%-- 
    Document   : insert
    Created on : Jun 6, 2025, 9:08:31 AM
    Author     : Admin
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page import="java.util.ArrayList" %>
<%@ page import="model.Human" %>
<%@ page import="model.HumanType" %>
<%@ page import="dal.DBContext" %>

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <h1>Add a human</h1>
        <form method="post" action="Insert">
            Name: <input type="text" name="name" required><br>
            DOB: <input type="date" name="dob" required><br>
            Gender:
            Male <input type="radio" name="gender" value="Male" required>
            Female <input type="radio" name="gender" value="Female"><br>
            Human Type:
            <select name="type" required>
                <% 
                    DBContext db = new DBContext();
                    ArrayList<HumanType> hts = db.getTypes();
                    for(HumanType ht : hts){
                %>
                <option value="<%= ht.getTypeiD() %>"><%= ht.getName() %></option>
                <% } %>
            </select><br>
            <input type="submit" value="Submit">
        </form>

    </body>
</html>
