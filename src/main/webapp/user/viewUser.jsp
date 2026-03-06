<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="com.oceanview.resort.model.User" %>

<%@ include file="../layout/header.jsp" %>

<%
    if (session.getAttribute("userId") == null) {
        response.sendRedirect(request.getContextPath() + "/login.jsp?error=Please+login+first");
        return;
    }

    User user = (User) request.getAttribute("user");

    if (user == null) {
        out.println("User not found");
        return;
    }
%>

<div class="container">
    <h2 class="page-title">User Details</h2>

    <div class="reservation-card">
        <div class="form-row">

            <div class="form-group">
                <label>User ID</label>
                <input type="text" value="<%= user.getUserId() %>" readonly>
            </div>

            <div class="form-group">
                <label>Full Name</label>
                <input type="text" value="<%= user.getFullName() %>" readonly>
            </div>

            <div class="form-group">
                <label>Username</label>
                <input type="text" value="<%= user.getUsername() %>" readonly>
            </div>

            <div class="form-group">
                <label>Email</label>
                <input type="text" value="<%= user.getEmail() %>" readonly>
            </div>

            <div class="form-group">
                <label>Role</label>
                <input type="text" value="<%= user.getRole() %>" readonly>
            </div>

            <div class="form-group">
                <label>Status</label>
                <input type="text" value="<%= user.getStatus() %>" readonly>
            </div>

        </div>

        <div class="form-buttons">
            <a href="<%=request.getContextPath()%>/UserServlet?action=edit&userId=<%= user.getUserId() %>"
               class="btn-save" style="text-decoration:none; display:inline-block;">
               Edit
            </a>

            <a href="<%=request.getContextPath()%>/UserServlet?action=list"
               class="btn-reset-link">Back</a>
        </div>
    </div>
</div>

<%@ include file="../layout/footer.jsp" %>