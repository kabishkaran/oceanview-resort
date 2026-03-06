<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="../layout/header.jsp" %>
<%@ include file="../layout/navbar.jsp" %>

<%
    if (session.getAttribute("userId") == null) {
        response.sendRedirect(request.getContextPath() + "/login.jsp?error=Please+login+first");
        return;
    }
%>

<div class="container">
    <h2 style="margin:18px 0;">Reservation Details</h2>

    <% Object r = request.getAttribute("reservation"); %>
    <% String err = (String) request.getAttribute("error"); %>

    <% if (err != null) { %>
        <div style="background:#ffecec;border:1px solid #ffb3b3;padding:10px;border-radius:8px;">
            <%= err %>
        </div>
    <% } else if (r == null) { %>
        <div style="background:#fff7e6;border:1px solid #ffe0a3;padding:10px;border-radius:8px;">
            No data found.
        </div>
    <% } else { %>
        <%
            com.oceanview.resort.model.ReservationViewModel res =
                (com.oceanview.resort.model.ReservationViewModel) r;
        %>

        <table border="1" cellpadding="10" cellspacing="0" style="background:#fff;border-radius:10px;overflow:hidden;">
            <tr><th>Reservation No</th><td><%= res.reservationNo %></td></tr>
            <tr><th>Guest</th><td><%= res.guestName %></td></tr>
            <tr><th>Contact</th><td><%= res.contactNumber %></td></tr>
            <tr><th>Email</th><td><%= res.email %></td></tr>
            <tr><th>Room</th><td><%= res.roomNumber %></td></tr>
            <tr><th>Room Type</th><td><%= res.roomType %></td></tr>
            <tr><th>Check-in</th><td><%= res.checkInDate %></td></tr>
            <tr><th>Check-out</th><td><%= res.checkOutDate %></td></tr>
            <tr><th>Status</th><td><%= res.status %></td></tr>
        </table>
    <% } %>
</div>

<%@ include file="../layout/footer.jsp" %>