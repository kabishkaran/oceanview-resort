<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.oceanview.resort.model.Room" %>

<!DOCTYPE html>
<html>
<head>
    <title>Add Reservation - Ocean View Resort</title>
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
</div>

<%
    if (session.getAttribute("userId") == null) {
        response.sendRedirect(request.getContextPath() + "/login.jsp?error=Please+login+first");
        return;
    }

    String error = (String) request.getAttribute("error");
    String msg = (String) request.getAttribute("msg");

    Object reservationNoObj = request.getAttribute("reservationNo");
    String reservationNo = reservationNoObj != null ? reservationNoObj.toString() : "";

    List<Room> rooms = (List<Room>) request.getAttribute("rooms");
%>

<div class="container">

    <h2 class="page-title">Add Reservation</h2>

    <% if (msg != null && !msg.isEmpty()) { %>
        <div class="alert success-alert"><%= msg %></div>
    <% } %>

    <% if (error != null && !error.isEmpty()) { %>
        <div class="alert error-alert"><%= error %></div>
    <% } %>

    <div id="guestFoundMessage" class="alert success-alert" style="display:none;">
        Existing guest found. Details loaded automatically.
    </div>

    <div class="reservation-card">
        <form action="<%=request.getContextPath()%>/ReservationServlet" method="post">

            <div class="form-row">

                <div class="form-group">
                    <label>Reservation Number</label>
                    <input type="text" name="reservationNo" value="<%= reservationNo %>" readonly>
                </div>

                <div class="form-group">
                    <label>Contact Number</label>
                    <input type="text" id="contactNumber" name="contactNumber" required maxlength="20" placeholder="07XXXXXXXX">
                </div>

                <div class="form-group">
                    <label>Email</label>
                    <input type="email" id="email" name="email" required maxlength="100" placeholder="guest@example.com">
                </div>

                <div class="form-group">
                    <label>Guest Name</label>
                    <input type="text" id="fullName" name="fullName" required maxlength="100" placeholder="Enter guest name">
                </div>

                <div class="form-group">
                    <label>Address</label>
                    <input type="text" id="address" name="address" maxlength="255" placeholder="Enter address">
                </div>

                <div class="form-group">
                    <label>Room</label>
                    <select name="roomId" required>
                        <option value="">Select Room</option>
                        <%
                            if (rooms != null) {
                                for (Room room : rooms) {
                        %>
                            <option value="<%= room.getRoomId() %>">
                                Room <%= room.getRoomNumber() %> - <%= room.getRoomType() %>
                            </option>
                        <%
                                }
                            }
                        %>
                    </select>
                </div>

                <div class="form-group">
                    <label>Check In Date</label>
                    <input type="date" name="checkInDate" required>
                </div>

                <div class="form-group">
                    <label>Check Out Date</label>
                    <input type="date" name="checkOutDate" required>
                </div>

            </div>

            <div class="form-buttons">
                <button type="submit" class="btn-save">Save Reservation</button>
                <button type="reset" class="btn-reset">Reset</button>
            </div>

        </form>
    </div>

</div>

<div class="footer">
    © 2026 Ocean View Resort
</div>

<script>
    async function lookupGuest() {
        const contact = document.getElementById("contactNumber").value.trim();
        const email = document.getElementById("email").value.trim();

        if (contact === "" && email === "") {
            return;
        }

        try {
            const url = "<%=request.getContextPath()%>/GuestLookupServlet?contactNumber="
                    + encodeURIComponent(contact)
                    + "&email="
                    + encodeURIComponent(email);

            const response = await fetch(url);
            const data = await response.json();

            if (data.found) {
                document.getElementById("fullName").value = data.fullName || "";
                document.getElementById("address").value = data.address || "";

                if (!document.getElementById("contactNumber").value) {
                    document.getElementById("contactNumber").value = data.contactNumber || "";
                }

                if (!document.getElementById("email").value) {
                    document.getElementById("email").value = data.email || "";
                }

                document.getElementById("guestFoundMessage").style.display = "block";
            } else {
                document.getElementById("guestFoundMessage").style.display = "none";
            }
        } catch (e) {
            console.error("Guest lookup failed", e);
        }
    }

    document.getElementById("contactNumber").addEventListener("blur", lookupGuest);
    document.getElementById("email").addEventListener("blur", lookupGuest);
</script>

</body>
</html>