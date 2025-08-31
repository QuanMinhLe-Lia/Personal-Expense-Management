<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="model.User"%>
<!DOCTYPE html>
<html>
    <head>
        <title>Profile</title>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
        <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.10.5/font/bootstrap-icons.css" rel="stylesheet">
    </head>
    <body class="container py-5">
        <%@include file="navbar.jsp"%>

        <% if (u != null) { %>
        <div>
            <h2>My Profile</h2>

            <!-- Avatar -->
            <img src="uploads/<%= (u.getAvatar() != null && !u.getAvatar().isEmpty()) ? u.getAvatar() : "default.png" %>" 
                 class="rounded-circle mb-3" style="width:100px;height:100px;">

            <p><strong>Username:</strong> <%= u.getUsername() %></p>
            <p><strong>Fullname:</strong> <%= u.getFullName() %></p>

            <!-- Change name -->
            <p>
                <a href="changeName.jsp" class="btn btn-primary me-2">Change Name</a>
            </p>

            <!-- Password + toggle eye -->
            <div class="mb-3" style="max-width: 400px;">
                <div class="d-flex align-items-center">
                    <strong class="form-label me-3 mb-0" style="width: 90px;">Password:</strong>
                    <div class="input-group flex-grow-1">
                        <input type="password" value="<%= u.getPassword() %>" id="password" class="form-control" readonly>
                        <span class="input-group-text" style="cursor: pointer;">
                            <i class="bi bi-eye-slash" id="togglePassword"></i>
                        </span>
                    </div>
                </div>
            </div>

            <!-- Change password -->
            <a href="changePassword.jsp" class="btn btn-warning">Change Password</a>

            <div class="mt-4" style="max-width: 400px;">
                <!-- Form upload avatar -->
                <form action="upload" method="post" enctype="multipart/form-data" class="mt-3">
                    <div class="input-group">
                        <input type="file" name="avatar" accept=".jpg,.jpeg,.png" class="form-control" required>
                        <button type="submit" class="btn btn-success">Upload Avatar</button>
                    </div>
                </form>

                <!-- Form delete avatar -->
                <form action="deleteAvatar" method="post" class="mt-3">
                    <button type="submit" class="btn btn-danger w-40">Delete Avatar</button>
                </form>
            </div>

            <hr>

            <!-- Xoá tài khoản -->
            <form action="confirmDelete.jsp" method="get">
                <button type="submit" class="btn btn-outline-danger mt-3">Delete Account</button>
            </form>
        </div>
        <% } %>

        <script>
            function confirmDeleteAccount() {
                return confirm("Are you sure you want to delete your account? This action cannot be undone!");
            }

            const togglePassword = document.querySelector('#togglePassword');
            const password = document.querySelector('#password');

            togglePassword.addEventListener('click', function () {
                const type = password.getAttribute('type') === 'password' ? 'text' : 'password';
                password.setAttribute('type', type);

                this.classList.toggle('bi-eye');
                this.classList.toggle('bi-eye-slash');
            });
        </script>
    </body>
</html>
