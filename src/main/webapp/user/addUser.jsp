<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="../layout/header.jsp" %>

<%
    if (session.getAttribute("userId") == null) {
        response.sendRedirect(request.getContextPath() + "/login.jsp?error=Please+login+first");
        return;
    }

    String error = request.getParameter("error");
    String msg = request.getParameter("msg");
%>

<div class="container">
    <h2 class="page-title">Add New User</h2>

    <% if (msg != null && !msg.trim().isEmpty()) { %>
        <div class="alert success-alert"><%= msg %></div>
    <% } %>

    <% if (error != null && !error.trim().isEmpty()) { %>
        <div class="alert error-alert"><%= error %></div>
    <% } %>

    <div class="reservation-card">
        <form action="<%=request.getContextPath()%>/UserServlet" method="post">
            <input type="hidden" name="action" value="insert">

            <div class="form-row">

                <div class="form-group">
                    <label>Username</label>
                    <input type="text" name="username" required>
                </div>

                <div class="form-group">
                    <label>Password</label>
                    <input type="password" name="password" required>
                </div>

                <div class="form-group">
                    <label>Role</label>
                    <select name="role" required>
                        <option value="">-- Select Role --</option>
                        <option value="ADMIN">ADMIN</option>
                        <option value="STAFF">STAFF</option>
                    </select>
                </div>

                <div class="form-group">
                    <label>Status</label>
                    <select name="status" required>
                        <option value="">-- Select Status --</option>
                        <option value="ACTIVE">ACTIVE</option>
                        <option value="INACTIVE">INACTIVE</option>
                    </select>
                </div>

            </div>

            <div class="form-buttons">
                <button type="submit" class="btn-save">Save User</button>
                <a href="<%=request.getContextPath()%>/UserServlet?action=list"
                   class="btn-reset-link">Back</a>
            </div>
        </form>
    </div>
</div>

<%@ include file="../layout/footer.jsp" %>