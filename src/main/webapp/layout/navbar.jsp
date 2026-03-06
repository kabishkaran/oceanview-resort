<%
    String role = (String) session.getAttribute("role");
%>

<div class="navbar">
    <a href="<%=request.getContextPath()%>/dashboard.jsp">Dashboard</a>
    <a href="<%=request.getContextPath()%>/ReservationServlet">Add Reservation</a>
    <a href="<%=request.getContextPath()%>/ReservationServlet?action=list">View Reservations</a>
    <a href="<%=request.getContextPath()%>/billing/bill.jsp">Billing</a>
    <a href="<%=request.getContextPath()%>/reports/reports.jsp">Reports</a>

    <% if ("ADMIN".equalsIgnoreCase(role)) { %>
        <a href="<%=request.getContextPath()%>/UserServlet?action=list">User Management</a>
    <% } %>

    <a href="<%=request.getContextPath()%>/help.jsp">Help</a>
    <a href="<%=request.getContextPath()%>/LogoutServlet"
       onclick="return confirm('Are you sure you want to logout?');">Logout</a>
</div>