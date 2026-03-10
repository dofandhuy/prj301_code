<%-- 
    Document   : list
    Created on : May 28, 2025, 4:58:59 PM
    Author     : Admin
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
        <style>table,tr,td{border: 1px solid}</style>
    </head>
    <body>
        <h1>HUman List</h1>
        type
        <select>
            <option>Student</option>
            <option>Teacher</option>
            <%// get all human type
                // create method in humancontext
                //out.print option tương ung
        </select>
        <table>
            <%@page import="dal.HumanContext" %>
            <%@page import="java.util.ArrayList" %>
            <%@page import="model.Human" %>
            <%
                HumanContext db= new HumanContext();
                ArrayList<Human> humans= ( ArrayList<Human>)request.getAttribute("humans");
                for(Human h:humans){
                out.println("<tr><td>"+h.getName()+"</td><td>"+h.getDob()+"</td><td>"+(h.isGender()?"Male":"Female")+"</td><td>"+h.getType().getName()"</td></tr>");
                }
            %>   
        </table>
    </body>
</html>

