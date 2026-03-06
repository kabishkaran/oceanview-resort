<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%
    if (session.getAttribute("userId") == null) {
        response.sendRedirect(request.getContextPath() + "/login.jsp?error=Please+login+first");
        return;
    }
%>
<%@ include file="../layout/header.jsp" %>
<!DOCTYPE html>
<html>
<div class="container">

    <div class="dash-hero">
        <div>
            <h1 class="dash-title">Welcome to Ocean View Resort</h1>
            <p class="dash-subtitle">
                Manage reservations, guest records, billing, and reports from one place.
            </p>
        </div>
        <div class="dash-badge">
            Staff Dashboard
        </div>
    </div>

    <div class="card-container">

    <div class="card">
        <div class="card-icon">📋</div>
        <h3>Add Reservation</h3>
        <p>Create a new booking with auto-generated reservation number and available room selection.</p>
        <a class="btn" href="<%=request.getContextPath()%>/ReservationServlet">Open</a>
    </div>

    <div class="card">
        <div class="card-icon">🔍</div>
        <h3>View Reservation</h3>
        <p>Find a reservation and view complete booking details.</p>
        <a class="btn" href="<%=request.getContextPath()%>/reservation/searchReservation.jsp">Open</a>
    </div>

    <div class="card">
        <div class="card-icon">💳</div>
        <h3>Billing</h3>
        <p>Calculate total bill based on number of nights and room rate.</p>
        <a class="btn" href="<%=request.getContextPath()%>/billing/bill.jsp">Open</a>
    </div>

    <div class="card">
        <div class="card-icon">📊</div>
        <h3>Reports</h3>
        <p>View useful reports such as occupancy, revenue, and reservations.</p>
        <a class="btn" href="<%=request.getContextPath()%>/ReportServlet">Open</a>
    </div>

    <%
    String userRole = (String) session.getAttribute("role");
    if ("ADMIN".equalsIgnoreCase(userRole)) {
    %>

    <div class="card">
        <div class="card-icon">👥</div>
        <h3>User Management</h3>
        <p>Create, update, or remove staff accounts and control system access.</p>
        <a class="btn" href="<%=request.getContextPath()%>/UserServlet?action=list">Open</a>
    </div>

    <% } %>

    <div class="card">
        <div class="card-icon">❓</div>
        <h3>Help</h3>
        <p>See guidance for staff on how to use the reservation system.</p>
        <a class="btn" href="<%=request.getContextPath()%>/help.jsp">Open</a>
    </div>

    <div class="card">
        <div class="card-icon">🚪</div>
        <h3>Logout</h3>
        <p>Safely end the current session and return to the login page.</p>
        <a class="btn btn-danger" href="<%=request.getContextPath()%>/LogoutServlet">Logout</a>
    </div>

</div>
</div>

<%@ include file="../layout/footer.jsp" %>

</body>
</html>