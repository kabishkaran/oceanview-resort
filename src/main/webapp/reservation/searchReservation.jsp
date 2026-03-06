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
    <h2 style="margin:18px 0;">Search Reservation</h2>

    <form action="<%=request.getContextPath()%>/ReservationServlet" method="get">
        <label>Reservation No</label>
        <input type="text" name="reservationNo" required maxlength="20" placeholder="RES-2026-0001">
        <button type="submit">Search</button>
    </form>
</div>

<%@ include file="../layout/footer.jsp" %>