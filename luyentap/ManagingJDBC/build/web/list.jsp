<%-- 
    Document   : lsit
    Created on : May 27, 2025, 10:07:38 PM
    Author     : FPT 1174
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
        <h1>Human lists :</h1>
        <a href="create.jsp"><button>Add a human </button><a>
        Type:
        <form method="GET" action="filter">
            <select name="type" onchange="this.form.submit()">
                <option value="0">ALL</option>
                <% 
                    for (HumanType x : humanTypes ) {
                %>
                <option value="<%= x.getTypeID() %>"> <%= x.getTypeName()%></option>
                <%
                    }
                %>
            </select>
            <button type="submit"> submit</button>
        </form>
        <p></p>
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


                <% 
                for (int i=0 ; i<humans.size();i++) {
                %>
                <tr>
                    <td><%= humans.get(i).getName() %></td>
                    <td><%= humans.get(i).getDob() %></td>
                    <td><%= humans.get(i).getGender() %></td>
                    <td><%= humans.get(i).getType().getTypeName() %></td>
                    <td> <a href="delete?hid=<%= humans.get(i).getID()%>"><button>delete</button></a></td>

                </tr>
                <%
                    }
                %>
            </tbody>
        </table>
    </body>
</html>
