<%-- 
    Document   : status
    Created on : Jul 1, 2025, 3:49:02 AM
    Author     : HP
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="model.Expense"%>
<%@page import="java.util.List"%>
<%@page import="model.User"%>
<%@ page import="java.text.DecimalFormat" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
        <title>JSP Page</title>
    </head>
    <body class="container py-5">
        <%@include file="navbar.jsp"%>

        <%
            double totalIncome = request.getAttribute("totalIncome") != null
                ? (Double) request.getAttribute("totalIncome") : 0.0;
            double totalExpense = request.getAttribute("totalExpense") != null
                ? (Double) request.getAttribute("totalExpense") : 0.0;
            double balance = totalIncome - totalExpense;
            DecimalFormat df = new DecimalFormat("#,###.##");
        %>

        <h2>Statistics</h2>
        <div class="row mt-4">
            <div class="col-md-4">
                <div class="card text-bg-success mb-3">
                    <div class="card-header">Total Income</div>
                    <div class="card-body">
                        <h3 class="card-title">$<%= df.format(totalIncome) %></h3>
                    </div>
                </div>
            </div>
            <div class="col-md-4">
                <div class="card text-bg-danger mb-3">
                    <div class="card-header">Total Expense</div>
                    <div class="card-body">
                        <h3 class="card-title">$<%= df.format(totalExpense) %></h3>
                    </div>
                </div>
            </div>
            <div class="col-md-4">
                <div class="card text-bg-primary mb-3">
                    <div class="card-header">Balance</div>
                    <div class="card-body">
                        <h3 class="card-title">$<%= df.format(balance) %></h3>
                    </div>
                </div>
            </div>
        </div>
    </body>
</html>
