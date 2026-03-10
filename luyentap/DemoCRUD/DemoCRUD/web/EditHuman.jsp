<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="Entity.Human"%>
<%
    Human h = (Human) request.getAttribute("human");
%>
<html>
<head><title>Sửa thông tin Human</title></head>
<body>
    <h2>Sửa thông tin người</h2>
    <form action="EditHumanServlet" method="post">
        <input type="hidden" name="humanid" value="<%= h.getHumanid() %>" />
        Tên: <input type="text" name="humanname" value="<%= h.getHumanname() %>"/><br/>
        Ngày sinh: <input type="date" name="humandob" value="<%= h.getHumandob() %>"/><br/>
        Giới tính: 
        <select name="humangender">
            <option <%= h.getHumangender().equals("Nam") ? "selected" : "" %>>Nam</option>
            <option <%= h.getHumangender().equals("Nữ") ? "selected" : "" %>>Nữ</option>
        </select><br/>
        Loại:
        <input type="number" name="typeid" value="<%= h.getTypeid() %>" /><br/>
        <input type="submit" value="Cập nhật"/>
    </form>
</body>
</html>
