<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="model.User"%>
<!DOCTYPE html>
<html>
    <head>
        <title>Change Name</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    </head>
    <body class="container py-5">
        <%@include file="navbar.jsp"%>        

        <h2>Change Name </h2>
        <form action="changeName" method="post" class="w-50">
            <div class="mb-3">
                <label>Username</label>
                <input type="text" name="username" class="form-control" 
                       value="<%= (u != null) ? u.getUsername() : "" %>">
            </div>
            <div class="mb-3">
                <label>Full Name</label>
                <input type="text" name="fullname" class="form-control" 
                       value="<%= (u != null) ? u.getFullName() : "" %>">
            </div>
            <button type="submit" class="btn btn-primary me-2">Save</button>
            <a href="profile.jsp" class="btn btn-secondary">Cancel</a>
        </form>
    </body>
</html>
