<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.oceanview.resort.model.ReservationViewModel" %>

<%@ include file="../layout/header.jsp" %>

<%
    if (session.getAttribute("userId") == null) {
        response.sendRedirect(request.getContextPath() + "/login.jsp?error=Please+login+first");
        return;
    }

    List<ReservationViewModel> reservations =
            (List<ReservationViewModel>) request.getAttribute("reservations");

    String msg = (String) request.getAttribute("msg");
    String error = (String) request.getAttribute("error");
%>

<div class="container">
    <h2 class="page-title">Reservations</h2>

    <% if (msg != null) { %>
        <div class="alert success-alert"><%= msg %></div>
    <% } %>

    <% if (error != null) { %>
        <div class="alert error-alert"><%= error %></div>
    <% } %>

    <div class="reservation-card">

        <div style="display:flex; justify-content:space-between; align-items:center; gap:10px; margin-bottom:15px; flex-wrap:wrap;">
            <input type="text"
                   id="reservationSearch"
                   placeholder="Search by reservation no, guest name, room, status..."
                   onkeyup="applyFiltersAndPagination()"
                   style="flex:1; min-width:250px; padding:10px; border:1px solid #ccc; border-radius:6px;">

            <select id="pageSize" onchange="changePageSize()" style="padding:10px; border:1px solid #ccc; border-radius:6px;">
                <option value="5">5 per page</option>
                <option value="10" selected>10 per page</option>
                <option value="20">20 per page</option>
                <option value="50">50 per page</option>
            </select>
        </div>

        <table class="bill-table" id="reservationTable">
            <thead>
                <tr>
                    <th>Reservation No</th>
                    <th>Guest Name</th>
                    <th>Room</th>
                    <th>Check In</th>
                    <th>Check Out</th>
                    <th>Status</th>
                    <th>Actions</th>
                </tr>
            </thead>
            <tbody id="reservationTableBody">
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
                    <td class="action-cell">
                        <div class="action-buttons">
                            <a class="btn-action btn-view"
                               href="<%=request.getContextPath()%>/ReservationServlet?action=view&reservationNo=<%= r.getReservationNo() %>">
                               View
                            </a>

                            <a class="btn-action btn-delete"
                               href="<%=request.getContextPath()%>/ReservationServlet?action=delete&reservationNo=<%= r.getReservationNo() %>"
                               onclick="return confirm('Are you sure you want to delete this reservation?');">
                               Delete
                            </a>
                        </div>
                    </td>
                </tr>
            <%
                    }
                } else {
            %>
                <tr>
                    <td colspan="7" style="text-align:center;">No reservations found.</td>
                </tr>
            <%
                }
            %>
            </tbody>
        </table>

        <div id="noResultsMessage" style="display:none; text-align:center; padding:15px;">
            No matching reservations found.
        </div>

        <div style="display:flex; justify-content:space-between; align-items:center; margin-top:15px; flex-wrap:wrap; gap:10px;">
            <div id="paginationInfo">Page 1 of 1</div>

            <div style="display:flex; gap:8px;">
                <button type="button" onclick="previousPage()" id="prevBtn"
                        style="padding:8px 14px; border:none; border-radius:6px; cursor:pointer;">
                    Previous
                </button>

                <button type="button" onclick="nextPage()" id="nextBtn"
                        style="padding:8px 14px; border:none; border-radius:6px; cursor:pointer;">
                    Next
                </button>
            </div>
        </div>

    </div>
</div>

<script>
    let currentPage = 1;
    let pageSize = 10;

    function getAllRows() {
        const tbody = document.getElementById("reservationTableBody");
        return Array.from(tbody.getElementsByTagName("tr")).filter(row => row.cells.length > 1);
    }

    function getFilteredRows() {
        const searchValue = document.getElementById("reservationSearch").value.toLowerCase().trim();
        const rows = getAllRows();

        return rows.filter(row => {
            const rowText = row.textContent || row.innerText;
            return rowText.toLowerCase().includes(searchValue);
        });
    }

    function applyFiltersAndPagination() {
        const allRows = getAllRows();
        const filteredRows = getFilteredRows();
        const noResultsMessage = document.getElementById("noResultsMessage");

        allRows.forEach(row => row.style.display = "none");

        const totalRows = filteredRows.length;
        const totalPages = Math.max(1, Math.ceil(totalRows / pageSize));

        if (currentPage > totalPages) {
            currentPage = totalPages;
        }

        const startIndex = (currentPage - 1) * pageSize;
        const endIndex = startIndex + pageSize;

        filteredRows.slice(startIndex, endIndex).forEach(row => {
            row.style.display = "";
        });

        noResultsMessage.style.display = totalRows === 0 ? "block" : "none";

        document.getElementById("paginationInfo").innerText =
                "Page " + currentPage + " of " + totalPages;

        document.getElementById("prevBtn").disabled = currentPage === 1;
        document.getElementById("nextBtn").disabled = currentPage === totalPages || totalRows === 0;
    }

    function previousPage() {
        if (currentPage > 1) {
            currentPage--;
            applyFiltersAndPagination();
        }
    }

    function nextPage() {
        const totalRows = getFilteredRows().length;
        const totalPages = Math.max(1, Math.ceil(totalRows / pageSize));

        if (currentPage < totalPages) {
            currentPage++;
            applyFiltersAndPagination();
        }
    }

    function changePageSize() {
        pageSize = parseInt(document.getElementById("pageSize").value);
        currentPage = 1;
        applyFiltersAndPagination();
    }

    window.onload = function () {
        applyFiltersAndPagination();
    };
</script>

<%@ include file="../layout/footer.jsp" %>