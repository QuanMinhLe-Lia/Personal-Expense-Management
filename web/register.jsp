<%-- 
    Document   : register
    Created on : Jul 1, 2025, 3:36:35 AM
    Author     : HP
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
        <title>JSP Page</title>
    </head>
    <body class="container py-5">

        <h2>Register</h2>

        <% 
            String error = (String) request.getAttribute("error");
            String msg = (String) request.getAttribute("msg");
        %>

        <% if (error != null) { %>
        <div class="alert alert-danger"><%= error %></div>
        <% } %>

        <% if (msg != null) { %>
        <div class="alert alert-success"><%= msg %></div>
        <% } %>

        <form action="register" method="post" class="w-50">
            <div class="mb-3">
                <label class="form-label">Username</label>
                <input name="username" class="form-control" required>
            </div>
            <div class="mb-3">
                <label class="form-label">Password</label>
                <input type="password" name="password" class="form-control" required>
            </div>
            <div class="mb-3">
                <label class="form-label">Full Name</label>
                <input name="fullname" class="form-control" required>
            </div>
            <button type="submit" class="btn btn-success">Register</button>
        </form>

        <p class="mt-3">Already have an account? <a href="login">Login</a></p>
    </body>
</html>
