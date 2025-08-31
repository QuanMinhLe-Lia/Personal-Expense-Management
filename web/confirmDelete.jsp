<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <title>Confirm Delete Account</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    </head>
    <body class="container py-5 text-center">
        <h3>You really want to delete this account?</h3>
        <div class="mt-4">
            <form action="deleteAccount" method="post" class="d-inline">
                <button type="submit" class="btn btn-danger">Yes, Delete</button>
            </form>
            <a href="profile.jsp" class="btn btn-secondary ms-2">No, Cancel</a>
        </div>
    </body>
</html>
