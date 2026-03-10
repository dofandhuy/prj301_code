<%-- 
    Document   : human
    Created on : May 30, 2025, 2:40:23 PM
    Author     : Admin
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page import="java.util.ArrayList" %>
<%@ page import="model.Human" %>
<%@ page import="model.HumanType" %>

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Human List</title>
    </head>
    <body>

        <% ArrayList<Human> humans = (ArrayList<Human>)  request.getAttribute("humans"); %>
        <% ArrayList<HumanType> humanTypes = (ArrayList<HumanType>)  request.getAttribute("humanTypes"); %>
        <h1>Human list :</h1>

        <% String msg = (String) request.getAttribute("message"); %>
        <% if (msg != null) { %>
        <p style="color: green;"><%= msg %></p>
        <% } %>
        Type:
        <form method="GET" action="filter">
            <select name="type" onchange="this.form.submit()">
                <option value="0" <%= (request.getAttribute("selectedType") == null || (int)request.getAttribute("selectedType") == 0) ? "selected" : "" %>>ALL</option>
                <% 
                    int selectedType = request.getAttribute("selectedType") != null ? (int) request.getAttribute("selectedType") : 0;
                    for (HumanType x : humanTypes ) {
                %>
                <option value="<%= x.getTypeiD() %>" <%= (selectedType == x.getTypeiD()) ? "selected" : "" %> > <%= x.getName() %></option>
                <%
                    }
                %>
            </select>
            Search name:
            <input type="text" name="keyword" value="<%= request.getAttribute("keyword") != null ? request.getAttribute("keyword") : "" %>"/>


            <button type="submit"> submit</button>
        </form>
        <table border="1" >

            <thead >
                <tr>
                    <th>Name</th>
                    <th>DOB</th>                  
                    <th>Gender</th>
                    <th>Type</th>
                </tr>
            </thead>
            <tbody>


                <% if (humans != null && !humans.isEmpty()) {
        for (int i = 0; i < humans.size(); i++) {
                %>
                <tr>
                    <td><%= humans.get(i).getName() %></td>
                    <td><%= humans.get(i).getDob() %></td>
                    <td><%= humans.get(i).getGender() %></td>
                    <td><%= humans.get(i).getType().getName() %></td>
                    <td><a href="delete?hid=<%= humans.get(i).getID() %>"><button>delete</button></a></td>
                </tr>
                <%
                       }
                   } else {
                %>
                <tr><td colspan="5">No human data found.</td></tr>
                <%
                   }
                %>
            </tbody>
        </table>
        <a href="insert.jsp"><button>INSERT  </button></a>
    </body>
</html>
