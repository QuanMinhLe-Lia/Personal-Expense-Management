<%-- 
    Document   : delete
    Created on : Jul 1, 2025, 4:22:57 AM
    Author     : HP
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="model.Expense"%>
<%@page import="java.util.List"%>
<%@page import="model.User"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
        <title>Delete Expenses</title>
    </head>
    <body class="container py-5">
        <%@include file="navbar.jsp"%>

        <h2>Manage Expenses Deletion</h2>

        <!-- Nút xóa toàn bộ -->
        <form action="delete" method="post" class="mb-4">
            <button type="submit" name="deall" class="btn btn-danger">Delete All Expenses</button>
        </form>

        <%
            Expense e = (Expense) request.getAttribute("expense");
            List<Expense> expenses = (List<Expense>) request.getAttribute("expenses");
        %>

        <% if (e != null) { %>
        <div class="alert alert-warning">
            <h4>Confirm Delete Expense</h4>
            <ul>
                <li>Amount: <%= e.getAmount() %></li>
                <li>Type: <%= e.getType() %></li>
                <li>Category: <%= e.getCategory() %></li>
                <li>Note: <%= e.getNote() %></li>
                <li>Date: <%= e.getDate() %></li>
            </ul>
            <form action="delete" method="post">
                <input type="hidden" name="id" value="<%= e.getExpenseId() %>">
                <button type="submit" name="deone" class="btn btn-danger">Yes, Delete This</button>
                <a href="delete" class="btn btn-secondary">Cancel</a>
            </form>
        </div>
        <% } %>

        <% if (expenses != null && !expenses.isEmpty()) { %>
        <table class="table table-bordered mt-4">
            <thead>
                <tr>
                    <th>Amount</th>
                    <th>Type</th>
                    <th>Category</th>
                    <th>Note</th>
                    <th>Date</th>
                    <th>Actions</th>
                </tr>
            </thead>
            <tbody>
                <% for (Expense ex : expenses) { %>
                <tr>
                    <td><%= ex.getAmount() %></td>
                    <td><%= ex.getType() %></td>
                    <td><%= ex.getCategory() %></td>
                    <td><%= ex.getNote() %></td>
                    <td><%= ex.getDate() %></td>
                    <td>
                        <a href="delete?id=<%= ex.getExpenseId() %>" class="btn btn-sm btn-danger">Delete</a>
                    </td>
                </tr>
                <% } %>
            </tbody>
        </table>
        <% } else { %>
        <div class="alert alert-info">No expenses found.</div>
        <% } %>
    </body>

</html>
