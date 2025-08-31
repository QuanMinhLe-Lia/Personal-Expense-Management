<%-- 
    Document   : list
    Created on : Jul 1, 2025, 4:24:08 AM
    Author     : HP
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List"%>
<%@page import="model.Expense"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
        <title>JSP Page</title>
    </head>
    <body class="container py-5">
        <%@include file="navbar.jsp"%>

        <h2>My Expenses</h2>
        <span>
<!--            <a href="add" class="btn btn-success mb-3">Add Expense</a>-->
            <button id="toggleButton" class="btn btn-success mb-3">Show</button>
        </span>

        <form action="list" method="post" class="mb-3 d-inline">
            <input type="text" name="cate"
                   value="<%= request.getParameter("cate") != null ? request.getParameter("cate") : "" %>"
                   placeholder="Search by Category">
            <input type="submit" value="Search" class="btn btn-success">
        </form>

        <%
            List<Expense> expenses = (List<Expense>) request.getAttribute("expenses");
            boolean hasData = expenses != null && !expenses.isEmpty();
        %>

        <table id="expenseTable" class="table table-bordered"
               style="display: <%= hasData ? "table" : "none" %>;">
            <tr>
                <th>Amount</th>
                <th>Type</th>
                <th>Category</th>
                <th>Note</th>
                <th>Date</th>
                <th>Actions</th>
            </tr>
            <%
                if (hasData) {
                    for (Expense e : expenses) {
            %>
            <tr>
                <td><%= e.getAmount() %></td>
                <td><%= e.getType() %></td>
                <td><%= e.getCategory() %></td>
                <td><%= e.getNote() %></td>
                <td><%= e.getDate() %></td>
                <td>
                    <a href="edit?id=<%= e.getExpenseId() %>" class="btn btn-warning btn-sm">Edit</a>
                    <a href="delete?id=<%= e.getExpenseId() %>" class="btn btn-danger btn-sm"
                       onclick="return confirm('Are you sure to delete this expense?')">Delete</a>
                </td>
            </tr>
            <%
                    }
                }
            %>
        </table>

        <script>
            const btn = document.getElementById('toggleButton');
            const table = document.getElementById('expenseTable');

            // Set nút theo trạng thái ban đầu
            if (table.style.display === "table") {
                btn.textContent = "Hide";
                btn.classList.remove("btn-success");
                btn.classList.add("btn-danger");
            }

            btn.addEventListener('click', function () {
                if (table.style.display === "none") {
                    table.style.display = "table";
                    btn.textContent = "Hide";
                    btn.classList.remove("btn-success");
                    btn.classList.add("btn-danger");
                } else {
                    table.style.display = "none";
                    btn.textContent = "Show";
                    btn.classList.remove("btn-danger");
                    btn.classList.add("btn-success");
                }
            });
        </script>
    </body>
</html>
