<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<link rel="stylesheet"
      href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css"
      referrerpolicy="no-referrer" />
<link rel="stylesheet" href="<%=request.getContextPath()%>/assets/css/style.css">
<%@ include file="layout/header.jsp" %>
<%@ include file="layout/navbar.jsp" %>

<div class="container">

    <div class="dash-hero">
        <div>
            <h1 class="dash-title">Dashboard</h1>
            <p class="dash-subtitle">Manage reservations, billing, reports, and staff support tools.</p>
        </div>
        <div class="dash-badge">
            <i class="fa-solid fa-water"></i>
            <span>Ocean View Resort</span>
        </div>
    </div>

    <div class="card-container">

        <div class="card">
            <div class="card-icon">
                <i class="fa-solid fa-calendar-check"></i>
            </div>
            <h3>Add Reservation</h3>
            <p>Create a new booking with guest details and dates.</p>
            <a class="btn" href="<%=request.getContextPath()%>/reservation/addReservation.jsp">Open</a>
        </div>

        <div class="card">
            <div class="card-icon">
                <i class="fa-solid fa-magnifying-glass"></i>
            </div>
            <h3>Search Reservation</h3>
            <p>Find bookings by reservation number or guest contact.</p>
            <a class="btn" href="<%=request.getContextPath()%>/reservation/searchReservation.jsp">Open</a>
        </div>

        <div class="card">
            <div class="card-icon">
                <i class="fa-solid fa-receipt"></i>
            </div>
            <h3>Billing</h3>
            <p>Calculate nights and print guest invoices.</p>
            <a class="btn" href="<%=request.getContextPath()%>/billing/bill.jsp">Open</a>
        </div>

        <div class="card">
            <div class="card-icon">
                <i class="fa-solid fa-chart-line"></i>
            </div>
            <h3>Reports</h3>
            <p>Check-ins, revenue, occupancy, and email status.</p>
            <a class="btn" href="<%=request.getContextPath()%>/reports/reports.jsp">Open</a>
        </div>

        <div class="card">
            <div class="card-icon">
                <i class="fa-solid fa-circle-question"></i>
            </div>
            <h3>Help</h3>
            <p>Guidelines and steps for staff to use the system.</p>
            <a class="btn" href="<%=request.getContextPath()%>/help.jsp">Open</a>
        </div>

        <div class="card">
            <div class="card-icon">
                <i class="fa-solid fa-right-from-bracket"></i>
            </div>
            <h3>Logout</h3>
            <p>Safely exit the system and end your session.</p>
            <a class="btn btn-danger" href="<%=request.getContextPath()%>/logout.jsp">Logout</a>
        </div>

    </div>
</div>

<%@ include file="layout/footer.jsp" %>