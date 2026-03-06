<%@ page import="com.oceanview.resort.model.ReservationViewModel" %>
<%@ include file="../layout/header.jsp" %>

<%
ReservationViewModel reservation =
        (ReservationViewModel) request.getAttribute("reservation");

if (reservation == null) {
    out.println("Reservation not found");
    return;
}

String error = (String) request.getAttribute("error");
String msg = (String) request.getAttribute("msg");
%>

<div class="container">

    <h2 class="page-title">Reservation Details</h2>

    <% if (msg != null && !msg.trim().isEmpty()) { %>
        <div class="alert alert-success"><%= msg %></div>
    <% } %>

    <% if (error != null && !error.trim().isEmpty()) { %>
        <div class="alert alert-danger"><%= error %></div>
    <% } %>

    <div class="reservation-card">

        <form action="<%=request.getContextPath()%>/ReservationServlet" method="post">

            <input type="hidden" name="action" value="update">

            <div class="form-row">

                <div class="form-group">
                    <label>Reservation Number</label>
                    <input type="text"
                           name="reservationNo"
                           value="<%= reservation.getReservationNo() %>"
                           readonly>
                </div>

                <div class="form-group">
                    <label>Guest Name</label>
                    <input type="text"
                           value="<%= reservation.getGuestName() %>"
                           readonly>
                </div>

                <div class="form-group">
                    <label>Check In Date</label>
                    <input type="date"
                           name="checkInDate"
                           value="<%= reservation.getCheckInDate() %>">
                </div>

                <div class="form-group">
                    <label>Check Out Date</label>
                    <input type="date"
                           name="checkOutDate"
                           value="<%= reservation.getCheckOutDate() %>">
                </div>

                <div class="form-group">
                    <label>Room ID</label>
                    <input type="number"
                           name="roomId"
                           value="<%= reservation.getRoomId() %>">
                </div>

                <div class="form-group">
                    <label>Status</label>
                    <input type="text"
                           value="<%= reservation.getStatus() %>"
                           readonly>
                </div>

            </div>

            <div class="form-buttons">
                <button type="submit" class="btn-save">Update Reservation</button>

                <a href="<%=request.getContextPath()%>/ReservationServlet?action=list"
                   class="btn-reset-link">Back</a>
            </div>

        </form>

    </div>
</div>

<%@ include file="../layout/footer.jsp" %>