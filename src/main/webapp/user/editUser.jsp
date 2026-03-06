<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="com.oceanview.resort.model.User" %>

<%@ include file="../layout/header.jsp" %>

<%
    if (session.getAttribute("userId") == null) {
        response.sendRedirect(request.getContextPath() + "/login.jsp?error=Please+login+first");
        return;
    }

    User user = (User) request.getAttribute("user");
    String error = request.getParameter("error");
    String msg = request.getParameter("msg");

    if (user == null) {
        out.println("User not found");
        return;
    }
%>

<div class="container">
    <h2 class="page-title">Edit User</h2>

    <% if (msg != null && !msg.trim().isEmpty()) { %>
        <div class="alert success-alert"><%= msg %></div>
    <% } %>

    <% if (error != null && !error.trim().isEmpty()) { %>
        <div class="alert error-alert"><%= error %></div>
    <% } %>

    <div class="reservation-card">
        <form action="<%=request.getContextPath()%>/UserServlet" method="post">
            <input type="hidden" name="action" value="update">
            <input type="hidden" name="userId" value="<%= user.getUserId() %>">

            <div class="form-row">

                <div class="form-group">
                    <label>Username</label>
                    <input type="text" name="username" value="<%= user.getUsername() %>" required>
                </div>

                <div class="form-group">
                    <label>New Password</label>
                    <input type="password" name="password" placeholder="Leave blank to keep current password">
                </div>

                <div class="form-group">
                    <label>Role</label>
                    <select name="role" required>
                        <option value="ADMIN" <%= "ADMIN".equalsIgnoreCase(user.getRole()) ? "selected" : "" %>>ADMIN</option>
                        <option value="STAFF" <%= "STAFF".equalsIgnoreCase(user.getRole()) ? "selected" : "" %>>STAFF</option>
                    </select>
                </div>

                <div class="form-group">
                    <label>Status</label>
                    <select name="status" required>
                        <option value="ACTIVE" <%= "ACTIVE".equalsIgnoreCase(user.getStatus()) ? "selected" : "" %>>ACTIVE</option>
                        <option value="INACTIVE" <%= "INACTIVE".equalsIgnoreCase(user.getStatus()) ? "selected" : "" %>>INACTIVE</option>
                    </select>
                </div>

            </div>

            <div class="form-buttons">
                <button type="submit" class="btn-save">Update User</button>
                <a href="<%=request.getContextPath()%>/UserServlet?action=list"
                   class="btn-reset-link">Back</a>
            </div>
        </form>
    </div>
</div>

<%@ include file="../layout/footer.jsp" %>