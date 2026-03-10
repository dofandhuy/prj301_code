<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List"%>
<%@page import="Entity.Human"%>
<%@page import="Entity.HumanType"%>
<%
    List<Human> list = (List<Human>) request.getAttribute("humanList");
%>
<html>
    <head><title>Danh sách người</title></head>
    <body>
        <h2>Danh sách Human</h2>
        <table border="1">
            <tr>
                <th>ID</th>
                <th>Tên</th>
                <th>Ngày sinh</th>
                <th>Giới tính</th>
                <th>Loại</th>
            </tr>
            <% for (Human h : list) { %>
            <tr>
                <td><%= h.getHumanid() %></td>
                <td><%= h.getHumanname() %></td>
                <td><%= h.getHumandob() %></td>
                <td><%= h.getHumangender() %></td>
                <td><%= h.getHumantype().getTypename() %></td>
                <td>
                    <a href="EditHumanServlet?humanid=<%= h.getHumanid() %>">Sửa</a>
                    <form action="DeleteHumanServlet" method="post" style="display:inline;">
                        <input type="hidden" name="humanid" value="<%= h.getHumanid() %>"/>
                        <input type="submit" value="Xóa" onclick="return confirm('Bạn chắc chắn muốn xoá?');"/>
                    </form>
                </td>

            </tr>
            <% } %>
            
        </table>
            
            <a href="./AddHumanServlet">Add human</a>
    </body>
</html>
