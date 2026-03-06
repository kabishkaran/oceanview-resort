<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.oceanview.resort.model.ReportSummary" %>
<%@ page import="com.oceanview.resort.model.ReservationViewModel" %>

<%
    if (session.getAttribute("userId") == null) {
        response.sendRedirect(request.getContextPath() + "/login.jsp?error=Please+login+first");
        return;
    }

    ReportSummary summary = (ReportSummary) request.getAttribute("summary");
    List<ReservationViewModel> reservations =
            (List<ReservationViewModel>) request.getAttribute("reservations");

    String fromDate = (String) request.getAttribute("fromDate");
    String toDate = (String) request.getAttribute("toDate");
%>

<%@ include file="../layout/header.jsp" %>

<div class="container">
    <h2 class="page-title">Reports Dashboard</h2>

    <div class="card-container" style="margin-bottom:20px;">
        <div class="card">
            <div class="card-icon">📋</div>
            <h3>Total Reservations</h3>
            <p style="font-size:28px; font-weight:bold;">
                <%= summary != null ? summary.getTotalReservations() : 0 %>
            </p>
        </div>

        <div class="card">
            <div class="card-icon">✅</div>
            <h3>Active Reservations</h3>
            <p style="font-size:28px; font-weight:bold;">
                <%= summary != null ? summary.getActiveReservations() : 0 %>
            </p>
        </div>

        <div class="card">
            <div class="card-icon">❌</div>
            <h3>Cancelled Reservations</h3>
            <p style="font-size:28px; font-weight:bold;">
                <%= summary != null ? summary.getCancelledReservations() : 0 %>
            </p>
        </div>

        <div class="card">
            <div class="card-icon">👥</div>
            <h3>Total Users</h3>
            <p style="font-size:28px; font-weight:bold;">
                <%= summary != null ? summary.getTotalUsers() : 0 %>
            </p>
        </div>
    </div>

    <div class="reservation-card" style="margin-bottom:20px;">
        <h3 style="margin-bottom:15px;">Filter Reservations by Check-In Date</h3>

        <form action="<%=request.getContextPath()%>/ReportServlet" method="get"
              style="display:flex; gap:10px; flex-wrap:wrap; align-items:end;">

            <div class="form-group">
                <label>From Date</label>
                <input type="date" name="fromDate" value="<%= fromDate != null ? fromDate : "" %>">
            </div>

            <div class="form-group">
                <label>To Date</label>
                <input type="date" name="toDate" value="<%= toDate != null ? toDate : "" %>">
            </div>

            <div class="form-group">
                <button type="submit" class="btn-save">Generate</button>
            </div>

            <div class="form-group">
                <a href="<%=request.getContextPath()%>/ReportServlet" class="btn-reset-link">Reset</a>
            </div>
        </form>
    </div>

    <div class="reservation-card">
        <h3 style="margin-bottom:15px;">Reservation Report</h3>

        <table class="bill-table">
            <thead>
                <tr>
                    <th>Reservation No</th>
                    <th>Guest Name</th>
                    <th>Room</th>
                    <th>Check In</th>
                    <th>Check Out</th>
                    <th>Status</th>
                </tr>
            </thead>
            <tbody>
            <%
                if (reservations != null && !reservations.isEmpty()) {
                    for (ReservationViewModel r : reservations) {
            %>
                <tr>
                    <td><%= r.getReservationNo() %></td>
                    <td><%= r.getGuestName() %></td>
                    <td><%= r.getRoomNumber() %> - <%= r.getRoomType() %></td>
                    <td><%= r.getCheckInDate() %></td>
                    <td><%= r.getCheckOutDate() %></td>
                    <td><%= r.getStatus() %></td>
                </tr>
            <%
                    }
                } else {
            %>
                <tr>
                    <td colspan="6" style="text-align:center;">No records found.</td>
                </tr>
            <%
                }
            %>
            </tbody>
        </table>
    </div>
</div>

<%@ include file="../layout/footer.jsp" %>