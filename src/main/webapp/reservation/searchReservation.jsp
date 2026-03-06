<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="com.oceanview.resort.model.ReservationViewModel" %>
<%@ include file="../layout/header.jsp" %>
<!DOCTYPE html>
<html>

<%
    if (session.getAttribute("userId") == null) {
        response.sendRedirect(request.getContextPath() + "/login.jsp?error=Please+login+first");
        return;
    }

    String error = (String) request.getAttribute("error");
    ReservationViewModel reservation = (ReservationViewModel) request.getAttribute("reservation");
%>

<div class="container">
    <h2 class="page-title">Reservation Details</h2>

    <% if (error != null) { %>
        <div class="alert error-alert"><%= error %></div>
    <% } else if (reservation != null) { %>

        <div class="bill-card">
            <table class="bill-table">
                <tr>
                    <th>Reservation Number</th>
                    <td><%= reservation.getReservationNo() %></td>
                </tr>
                <tr>
                    <th>Guest Name</th>
                    <td><%= reservation.getGuestName() %></td>
                </tr>
                <tr>
                    <th>Contact Number</th>
                    <td><%= reservation.getContactNumber() %></td>
                </tr>
                <tr>
                    <th>Email</th>
                    <td><%= reservation.getEmail() %></td>
                </tr>
                <tr>
                    <th>Room Number</th>
                    <td><%= reservation.getRoomNumber() %></td>
                </tr>
                <tr>
                    <th>Room Type</th>
                    <td><%= reservation.getRoomType() %></td>
                </tr>
                <tr>
                    <th>Check In Date</th>
                    <td><%= reservation.getCheckInDate() %></td>
                </tr>
                <tr>
                    <th>Check Out Date</th>
                    <td><%= reservation.getCheckOutDate() %></td>
                </tr>
                <tr>
                    <th>Status</th>
                    <td><%= reservation.getStatus() %></td>
                </tr>
            </table>

            <div class="form-buttons">
                <a href="<%=request.getContextPath()%>/reservation/searchReservation.jsp" class="btn-reset-link">Back</a>
            </div>
        </div>

    <% } else { %>
        <div class="alert error-alert">No reservation data found.</div>
    <% } %>
</div>

<%@ include file="../layout/footer.jsp" %>

</body>
</html>