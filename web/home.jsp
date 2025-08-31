<%-- 
    Document   : home
    Created on : Jul 1, 2025, 3:30:57 AM
    Author     : HP
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page import="model.User" %>
<%@page session="true"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
        <title>JSP Page</title>
    </head>
    <body class="container py-5">

        <% 
            Integer user = (Integer) session.getAttribute("user");
            if (user == null) {
                response.sendRedirect("index.html");
                return;
            }
        %>
        
        <% 
            User x = (User) session.getAttribute("x");
            if (user == null) {
                response.sendRedirect("index.html");
                return;
            }
        %>

        <%@ include file="navbar.jsp" %>

        <h2>Hello, <%= x.getFullName() %>!</h2>
        <p>Welcome to the personal expense management system.</p>
        <img src="https://sonit.me/assets/images/welcome-sonit-me-50fb8d5ea1abdbaa30f9eeea9207db45.jpg" alt="Mô tả" style="width:500px;">
    </body>
</html>
