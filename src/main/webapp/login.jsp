<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Login - Ocean View Resort</title>
    <link rel="stylesheet" href="<%=request.getContextPath()%>/assets/css/style.css">
</head>
<body>

<div class="login-page">
    <div class="login-box">
        <h2>Ocean View Resort</h2>
        <p style="text-align:center; margin-top:6px; color:#666;">Staff Login</p>

        <% String err = request.getParameter("error"); %>
        <% if (err != null) { %>
            <div style="background:#ffe6e6;color:#b30000;padding:10px;border-radius:6px;margin:12px 0;">
                <%= err %>
            </div>
        <% } %>

        <form action="<%=request.getContextPath()%>/AuthServlet" method="post">
            <input type="text" name="username" placeholder="Username" required maxlength="50">
            <input type="password" name="password" placeholder="Password" required maxlength="50">
            <button type="submit">Login</button>
        </form>
    </div>
</div>

</body>
</html>