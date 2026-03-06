<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<%
    if (session.getAttribute("userId") == null) {
        response.sendRedirect(request.getContextPath() + "/login.jsp?error=Please+login+first");
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
    <title>Dashboard - Ocean View Resort</title>
    <meta charset="UTF-8">
    <link rel="stylesheet" href="<%=request.getContextPath()%>/assets/css/style.css?v=7">
</head>
<body>

<div class="header">
    Ocean View Resort Reservation System
</div>

<div class="navbar">
    <a href="<%=request.getContextPath()%>/dashboard.jsp">Dashboard</a>
    <a href="<%=request.getContextPath()%>/ReservationServlet">Add Reservation</a>
    <a href="<%=request.getContextPath()%>/reservation/searchReservation.jsp">Search Reservation</a>
    <a href="<%=request.getContextPath()%>/billing/bill.jsp">Billing</a>
    <a href="<%=request.getContextPath()%>/reports/reports.jsp">Reports</a>
    <a href="<%=request.getContextPath()%>/help.jsp">Help</a>
    <a href="<%=request.getContextPath()%>/LogoutServlet">Logout</a>
</div>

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
            <h3>Search Reservation</h3>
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
            <a class="btn" href="<%=request.getContextPath()%>/reports/reports.jsp">Open</a>
        </div>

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

<div class="footer">
    © 2026 Ocean View Resort
</div>

</body>
</html>