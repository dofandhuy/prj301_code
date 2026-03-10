<%-- 
    Document   : admin
    Created on : Mar 1, 2022, 8:29:12 PM
    Author     : hd
--%>


<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List"%>
<%@page import="pe.models.HouseDTO"%>
<%@page import="pe.models.UserDTO"%>
<%
    UserDTO user = (UserDTO) session.getAttribute("LOGIN_USER");
    if (user == null) {
        response.sendRedirect("login.jsp");
        return;
    }

    List<HouseDTO> houseList = (List<HouseDTO>) request.getAttribute("HOUSE_LIST");
    String search = request.getParameter("search");
    if (search == null) {
        search = "";
    }
%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>House List</title>
    </head>
    <body>
        <h1>Welcome, <%= user.getName()%></h1>
        <form action="MainController" method="POST">
            <input type="text" name="search" value="<%= search%>" placeholder="Search house by name" />
            <input type="submit" name="action" value="Search" />
        </form>

        <h2>House List</h2>
        <table border="1" cellpadding="5" cellspacing="0">
            <tr>
                <th>ID</th>
                <th>Name</th>
                <th>Description</th>
                <th>Price</th>
                <th>Size</th>
                <th>Action</th>
            </tr>
            <%
                if (houseList != null && !houseList.isEmpty()) {
                    for (HouseDTO house : houseList) {
            %>
            <tr>
                <td><%= house.getId()%></td>
                <td><%= house.getName()%></td>
                <td><%= house.getDescription()%></td>
                <td><%= house.getPrice()%></td>
                <td><%= house.getSize()%></td>
                <td>
                    <form action="MainController" method="POST" style="display:inline;">
                        <input type="hidden" name="id" value="<%= house.getId()%>" />
                        <input type="submit" name="action" value="Update" />
                    </form>
                </td>
            </tr>
            <%
                }
            } else {
            %>
            <tr>
                <td colspan="6">No houses found.</td>
            </tr>
            <%
                }
            %>
        </table>
        <%
            HouseDTO houseUpdate = (HouseDTO) request.getAttribute("HOUSE_UPDATE");
            if (houseUpdate != null) {
        %>
        <h2>Update House</h2>
        <form action="MainController" method="POST">
            <input type="hidden" name="id" value="<%= houseUpdate.getId()%>" />
            <label>Name:</label>
            <input type="text" name="name" value="<%= houseUpdate.getName()%>" required /><br/>
            <label>Description:</label>
            <input type="text" name="description" value="<%= houseUpdate.getDescription()%>" required /><br/>
            <label>Price:</label>
            <input type="number" name="price" value="<%= houseUpdate.getPrice()%>" required /><br/>
            <label>Size:</label>
            <input type="number" name="size" value="<%= houseUpdate.getSize()%>" required /><br/>
            <input type="submit" name="action" value="SaveUpdate" />
        </form>
        <%
            }
        %>

        <form action="MainController" method="POST">
            <input type="submit" name="action" value="Logout" />
        </form>


    </body>
</html>
