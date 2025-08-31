<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <title>Change Password</title>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
        <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.10.5/font/bootstrap-icons.css" rel="stylesheet">
    </head>
    <body class="container py-5">
        <%@include file="navbar.jsp"%>

        <h2>Change Password</h2>

        <% if (u != null) { %>
        <form action="changePassword" method="post" class="w-50">
            <div class="mb-3">
                <label>Current Password</label>
                <div class="input-group">
                    <input type="password" value="<%= u.getPassword() %>" id="currentPassword" class="form-control" readonly>
                    <span class="input-group-text" style="cursor:pointer;">
                        <i class="bi bi-eye-slash" id="toggleCurrentPassword"></i>
                    </span>
                </div>
            </div>

            <div class="mb-3">
                <label>New Password</label>
                <input type="password" name="newPassword" class="form-control" required>
            </div>

            <button type="submit" class="btn btn-primary">Change Password</button>
        </form>
        <% } %>

        <script>
            const toggleCurrentPassword = document.querySelector('#toggleCurrentPassword');
            const currentPassword = document.querySelector('#currentPassword');

            toggleCurrentPassword.addEventListener('click', function () {
                const type = currentPassword.getAttribute('type') === 'password' ? 'text' : 'password';
                currentPassword.setAttribute('type', type);
                this.classList.toggle('bi-eye');
                this.classList.toggle('bi-eye-slash');
            });
        </script>
    </body>
</html>
