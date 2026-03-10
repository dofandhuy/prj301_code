<%@ page session="true" %>
<html>
<head><title>Hello Page</title></head>
<body>
    <h2>Welcome, <%= session.getAttribute("name") %>!</h2>
</body>
</html>
