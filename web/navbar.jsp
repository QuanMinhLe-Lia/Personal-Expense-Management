<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="model.User"%>

<!-- Không nên khai báo biến trùng với các file khác -->
<%
    User u = (User) session.getAttribute("x"); // Lấy user từ session
%>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>

<nav class="navbar navbar-expand-lg navbar-light bg-light mb-4">
    <div class="container-fluid">

        <!-- Logo hoặc tên ứng dụng -->
        <a class="navbar-brand" href="home.jsp">ExpenseApp</a>

        <!-- Nút toggle cho responsive -->
        <button class="navbar-toggler" type="button" data-bs-toggle="collapse"
                data-bs-target="#navbarNav" aria-controls="navbarNav"
                aria-expanded="false" aria-label="Toggle navigation">
            <span class="navbar-toggler-icon"></span>
        </button>

        <!-- Menu chính -->
        <div class="collapse navbar-collapse" id="navbarNav">
            <!-- Menu bên trái -->
            <ul class="navbar-nav me-auto">
                <li class="nav-item"><a class="nav-link" href="home.jsp">HomePage</a></li>

                <li class="nav-item dropdown">
                    <a class="nav-link dropdown-toggle" href="#" id="navbarDropdown" 
                       role="button" data-bs-toggle="dropdown" aria-expanded="false">
                        Feature
                    </a>
                    <ul class="dropdown-menu" aria-labelledby="navbarDropdown">
                        <li><a class="dropdown-item" href="list.jsp">List</a></li>
                        <li><a class="dropdown-item" href="add.jsp">Add</a></li>
                        <li><a class="dropdown-item" href="delete">Delete</a></li>
                        <li><a class="dropdown-item" href="edit">Edit</a></li>
                        <li><a class="dropdown-item" href="status">Statistical</a></li>
                    </ul>
                </li>

                <li class="nav-item"><a class="nav-link" href="logout">Logout</a></li>
            </ul>

            <!-- Avatar góc phải -->
            <% if (u != null) { %>
            <a href="profile.jsp" title="View Profile">
                <img src="uploads/<%= u.getAvatar() != null ? u.getAvatar() : "default.png" %>" 
                     class="rounded-circle" 
                     style="width:40px;height:40px;object-fit:cover;">
            </a>
            <% } %>
        </div>
    </div>
</nav>
