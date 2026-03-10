<%-- 
    Document   : login
    Created on : Mar 11, 2022, 9:02:11 PM
    Author     : hd
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Login Page</title>
    </head>
    <body>
        <!--your code here-->
        <h2>Login</h2>
        
        <% 
            String error = (String) request.getAttribute("ERROR");
            if (error != null) {
        %>
        <div style="color: red;">
            <%= error %>
        </div>
        <% } %>
        
        <form action="MainController" method="POST">
            <div>
                <label for="userID">User ID:</label>
                <input type="text" id="userID" name="userID" required>
            </div>
            <br/>
            <div>
                <label for="password">Password:</label>
                <input type="password" id="password" name="password" required>
            </div>
            <br/>
            <input type="submit" name="action" value="Login">
        </form>
    </body>
    
</html>

