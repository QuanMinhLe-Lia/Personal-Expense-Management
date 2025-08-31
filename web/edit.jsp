<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="model.Expense"%>
<%@page import="java.util.List"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
        <title>Edit Expense</title>
    </head>
    <body class="container py-5">
        <%@include file="navbar.jsp"%>

        <%
            Expense expense = (Expense) request.getAttribute("expense");
            List<Expense> expenses = (List<Expense>) request.getAttribute("expenses");
            String hideParam = request.getParameter("hide");
        %>

        <h2>Edit Expenses</h2>

        <!-- Nút Hide (nếu đang hiển thị) -->
        <% if (!"true".equals(hideParam)) { %>
        <a href="edit?hide=true" class="btn btn-secondary mb-4">Hide</a>
        <% } else { %>
        <a href="edit" class="btn btn-success mb-4">Show</a>
        <% } %>

        <!-- Danh sách expenses -->
        <div id="expensesList" style="display: <%= "true".equals(hideParam) ? "none" : "block" %>;">
            <% if (expenses != null && !expenses.isEmpty()) { %>
            <table class="table table-bordered mt-3">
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
                            <a href="edit?id=<%= ex.getExpenseId() %>" class="btn btn-sm btn-primary">Edit</a>
                        </td>
                    </tr>
                    <% } %>
                </tbody>
            </table>
            <% } else { %>
            <div class="alert alert-info mt-3">No expenses found.</div>
            <% } %>
        </div>

        <!-- Form edit -->
        <h4 class="mt-5">Edit Expense Details</h4>
        <form action="edit" method="post" class="w-50 mb-5">
            <input type="hidden" name="expenseId" value="<%= (expense != null) ? expense.getExpenseId() : 0 %>">

            <div class="mb-3">
                <label>Amount</label>
                <input type="number" step="0.01" name="amount"
                       value="<%= (expense != null) ? expense.getAmount() : "" %>"
                       class="form-control" required>
            </div>

            <div class="mb-3">
                <label>Type</label>
                <select name="type" class="form-control" required>
                    <option value="Income" <%= (expense != null && "Income".equals(expense.getType())) ? "selected" : "" %>>Income</option>
                    <option value="Expense" <%= (expense != null && "Expense".equals(expense.getType())) ? "selected" : "" %>>Expense</option>
                </select>
            </div>

            <div class="mb-3">
                <label>Category</label>
                <input type="text" name="category"
                       value="<%= (expense != null) ? expense.getCategory() : "" %>"
                       class="form-control" required>
            </div>

            <div class="mb-3">
                <label>Note</label>
                <textarea name="note" class="form-control"><%= (expense != null) ? expense.getNote() : "" %></textarea>
            </div>

            <div class="mb-3">
                <label>Date</label>
                <input type="date" name="date"
                       value="<%= (expense != null) ? new java.text.SimpleDateFormat("yyyy-MM-dd").format(expense.getDate()) : "" %>"
                       class="form-control" required>
            </div>

            <button type="submit" class="btn btn-primary">Update</button>
        </form>
    </body>
</html>
