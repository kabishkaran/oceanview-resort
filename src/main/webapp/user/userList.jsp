<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.oceanview.resort.model.User" %>

<%@ include file="../layout/header.jsp" %>

<%
    if (session.getAttribute("userId") == null) {
        response.sendRedirect(request.getContextPath() + "/login.jsp?error=Please+login+first");
        return;
    }

    List<User> users = (List<User>) request.getAttribute("users");
    String msg = (String) request.getAttribute("msg");
    String error = (String) request.getAttribute("error");
%>

<div class="container">
    <h2 class="page-title">User Management</h2>

    <% if (msg != null && !msg.trim().isEmpty()) { %>
        <div class="alert success-alert"><%= msg %></div>
    <% } %>

    <% if (error != null && !error.trim().isEmpty()) { %>
        <div class="alert error-alert"><%= error %></div>
    <% } %>

    <div class="reservation-card">

        <div style="display:flex; justify-content:space-between; align-items:center; gap:10px; margin-bottom:15px; flex-wrap:wrap;">
            <input type="text"
                   id="userSearch"
                   placeholder="Search by username, role, status..."
                   onkeyup="applyFiltersAndPagination()"
                   style="flex:1; min-width:250px; padding:10px; border:1px solid #ccc; border-radius:6px;">

            <div style="display:flex; gap:10px; align-items:center;">
                <select id="pageSize" onchange="changePageSize()" style="padding:10px; border:1px solid #ccc; border-radius:6px;">
                    <option value="5">5 per page</option>
                    <option value="10" selected>10 per page</option>
                    <option value="20">20 per page</option>
                    <option value="50">50 per page</option>
                </select>

                <a href="<%=request.getContextPath()%>/UserServlet?action=add"
                   class="btn-save"
                   style="text-decoration:none; display:inline-block; padding:10px 16px;">
                   + Add User
                </a>
            </div>
        </div>

        <table class="bill-table" id="userTable">
            <thead>
                <tr>
                    <th>User ID</th>
                    <th>Username</th>
                    <th>Role</th>
                    <th>Status</th>
                    <th>Created At</th>
                    <th>Modified At</th>
                    <th>Actions</th>
                </tr>
            </thead>
            <tbody id="userTableBody">
            <%
                if (users != null && !users.isEmpty()) {
                    for (User u : users) {
            %>
                <tr>
                    <td><%= u.getUserId() %></td>
                    <td><%= u.getUsername() %></td>
                    <td><%= u.getRole() %></td>
                    <td><%= u.getStatus() %></td>
                    <td><%= u.getCreatedAt() %></td>
                    <td><%= u.getModifiedAt() %></td>
                    <td class="action-cell">
                        <div class="action-buttons">
                            <a class="btn-action btn-view"
                               href="<%=request.getContextPath()%>/UserServlet?action=edit&userId=<%= u.getUserId() %>">
                               Edit
                            </a>

                            <a class="btn-action btn-delete"
                               href="<%=request.getContextPath()%>/UserServlet?action=delete&userId=<%= u.getUserId() %>"
                               onclick="return confirm('Are you sure you want to delete this user?');">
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
                    <td colspan="7" style="text-align:center;">No users found.</td>
                </tr>
            <%
                }
            %>
            </tbody>
        </table>

        <div id="noResultsMessage" style="display:none; text-align:center; padding:15px;">
            No matching users found.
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
        const tbody = document.getElementById("userTableBody");
        return Array.from(tbody.getElementsByTagName("tr")).filter(row => row.cells.length > 1);
    }

    function getFilteredRows() {
        const searchValue = document.getElementById("userSearch").value.toLowerCase().trim();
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