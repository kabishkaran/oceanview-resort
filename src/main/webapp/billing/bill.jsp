<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="../layout/header.jsp" %>
<!DOCTYPE html>
<html>
<head>
    <title>Billing - Ocean View Resort</title>
    <meta charset="UTF-8">
    <link rel="stylesheet" href="<%=request.getContextPath()%>/assets/css/style.css?v=8">
</head>
<body>


<%
    String error = (String) request.getAttribute("error");
%>

<div class="container">
    <h2 class="page-title">Calculate Bill</h2>

    <% if (error != null) { %>
        <div class="alert error-alert"><%= error %></div>
    <% } %>

    <div class="reservation-card">
        <form action="<%=request.getContextPath()%>/BillingServlet" method="get">
            <div class="form-row">
                <div class="form-group">
                    <label>Reservation Number</label>
                    <input type="text" name="reservationNo" required placeholder="Enter reservation number">
                </div>
            </div>

            <div class="form-buttons">
                <button type="submit" class="btn-save">Generate Bill</button>
                <button type="reset" class="btn-reset">Reset</button>
            </div>
        </form>
    </div>
</div>
<%@ include file="../layout/footer.jsp" %>

</body>
</html>