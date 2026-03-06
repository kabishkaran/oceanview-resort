<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="com.oceanview.resort.model.BillViewModel" %>
<!DOCTYPE html>
<html>
<head>
    <title>Print Bill - Ocean View Resort</title>
    <meta charset="UTF-8">
    <link rel="stylesheet" href="<%=request.getContextPath()%>/assets/css/style.css?v=9">
</head>
<body>

<%
    if (session.getAttribute("userId") == null) {
        response.sendRedirect(request.getContextPath() + "/login.jsp?error=Please+login+first");
        return;
    }

    BillViewModel bill = (BillViewModel) request.getAttribute("bill");

    if (bill == null) {
        response.sendRedirect(request.getContextPath() + "/billing/bill.jsp");
        return;
    }
%>

<div class="container">
    <div class="bill-card">

        <div class="bill-header">
            <h1>Ocean View Resort</h1>
            <p>Guest Bill / Invoice</p>
        </div>

        <table class="bill-table">
            <tr>
                <th>Reservation Number</th>
                <td><%= bill.getReservationNo() %></td>
            </tr>
            <tr>
                <th>Guest Name</th>
                <td><%= bill.getGuestName() %></td>
            </tr>
            <tr>
                <th>Room Number</th>
                <td><%= bill.getRoomNumber() %></td>
            </tr>
            <tr>
                <th>Room Type</th>
                <td><%= bill.getRoomType() %></td>
            </tr>
            <tr>
                <th>Check In Date</th>
                <td><%= bill.getCheckInDate() %></td>
            </tr>
            <tr>
                <th>Check Out Date</th>
                <td><%= bill.getCheckOutDate() %></td>
            </tr>
            <tr>
                <th>Total Nights</th>
                <td><%= bill.getTotalNights() %></td>
            </tr>
            <tr>
                <th>Rate Per Night</th>
                <td>LKR <%= String.format("%.2f", bill.getRatePerNight()) %></td>
            </tr>
            <tr class="bill-total-row">
                <th>Total Amount</th>
                <td>LKR <%= String.format("%.2f", bill.getTotalAmount()) %></td>
            </tr>
        </table>

        <div class="form-buttons no-print">
            <button type="button" class="btn-save" onclick="window.print()">Print Bill</button>
            <a href="<%=request.getContextPath()%>/billing/bill.jsp" class="btn-reset-link">Back</a>
        </div>

    </div>
</div>

</body>
</html>