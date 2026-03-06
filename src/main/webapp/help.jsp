<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<%
    if (session.getAttribute("userId") == null) {
        response.sendRedirect(request.getContextPath() + "/login.jsp?error=Please+login+first");
        return;
    }
%>

<%@ include file="layout/header.jsp" %>

<div class="container">

    <div class="page-header">
        <div class="page-header-left">
            <div class="page-icon">❓</div>
            <div>
                <h2 class="page-title">System Help</h2>
                <p class="page-subtitle">
                    Learn how to use the Ocean View Resort Reservation System.
                </p>
            </div>
        </div>
    </div>

    <div class="help-grid">

        <div class="help-card">
            <div class="help-icon">📋</div>
            <h3>Add Reservation</h3>
            <p>Create a new booking for a guest.</p>

            <ul>
                <li>Enter contact number or email.</li>
                <li>Existing guest details load automatically.</li>
                <li>Select room and dates.</li>
                <li>Click <b>Save Reservation</b>.</li>
            </ul>
        </div>

        <div class="help-card">
            <div class="help-icon">🔍</div>
            <h3>View Reservations</h3>
            <p>See all reservations in the system.</p>

            <ul>
                <li>Search reservations easily.</li>
                <li>Click <b>View</b> to see details.</li>
                <li>Edit reservation if needed.</li>
            </ul>
        </div>

        <div class="help-card">
            <div class="help-icon">❌</div>
            <h3>Cancel Reservation</h3>
            <p>If a guest cancels their booking.</p>

            <ul>
                <li>Open reservation details.</li>
                <li>Click <b>Cancel Reservation</b>.</li>
                <li>Status changes to <b>Cancelled</b>.</li>
            </ul>
        </div>

        <div class="help-card">
            <div class="help-icon">💳</div>
            <h3>Billing</h3>
            <p>Calculate payment for guest stay.</p>

            <ul>
                <li>Enter reservation number.</li>
                <li>Total bill is calculated automatically.</li>
                <li>Based on room rate and nights stayed.</li>
            </ul>
        </div>

        <div class="help-card">
            <div class="help-icon">📊</div>
            <h3>Reports</h3>
            <p>View system reports and statistics.</p>

            <ul>
                <li>Total reservations.</li>
                <li>Active reservations.</li>
                <li>Cancelled reservations.</li>
                <li>Date filtered reports.</li>
            </ul>
        </div>

        <div class="help-card">
            <div class="help-icon">👥</div>
            <h3>User Management</h3>
            <p>Admin users manage staff accounts.</p>

            <ul>
                <li>Create new users.</li>
                <li>Edit roles and status.</li>
                <li>Delete inactive users.</li>
            </ul>
        </div>

        <div class="help-card">
            <div class="help-icon">🚪</div>
            <h3>Logout</h3>
            <p>Securely exit the system.</p>

            <ul>
                <li>Click <b>Logout</b> in the menu.</li>
                <li>Session will end immediately.</li>
            </ul>
        </div>

    </div>

</div>

<%@ include file="layout/footer.jsp" %>