<%-- 
    Document   : create
    Created on : Jun 4, 2025, 5:26:21 PM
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
        <form mthod="post" action="Create">

            DOB: <input type="date" name=="dob>
            Gender: Male <input type="radio" name="gender" value="0">
            Female <input type="radio" name="gender" value="1">

            Human Type: <select > 
                <%
                    DBContext db= new DBContext();
                    ArrayList<HumanType> hts= db.getHumanTypes();
                    for(HumanType ht:hts){
                    out.print("option"
                    +"value=\'"+ht.getTypeID()+"\'>"+ ht.getTypeName()+"</option>");
                    }%>
            </select>
            <input type="submit" value="submit">
        </form>
    </body>
</html>
