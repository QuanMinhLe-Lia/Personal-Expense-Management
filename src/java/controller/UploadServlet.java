/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.Part;
import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;
import model.User;
import dal.UserDAO;
import java.io.PrintWriter;

@MultipartConfig
public class UploadServlet extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet UploadServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet UploadServlet at " + request.getContextPath() + "</h1>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        User user = (session != null) ? (User) session.getAttribute("x") : null;

        if (user == null) {
            response.sendRedirect("login");
            return;
        }

        Part part = request.getPart("avatar");

        // Check chưa chọn file
        if (part == null || part.getSubmittedFileName() == null || part.getSubmittedFileName().isEmpty()) {
            request.setAttribute("message", "You must choose file.");
            request.getRequestDispatcher("profile.jsp").forward(request, response);
            return;
        }

        // Lấy tên file
        String fileName = Paths.get(part.getSubmittedFileName()).getFileName().toString();
        String fileExt = "";
        int dotIndex = fileName.lastIndexOf(".");
        if (dotIndex >= 0) {
            fileExt = fileName.substring(dotIndex + 1).toLowerCase();
        }

        // Check chỉ cho jpg/jpeg/png
        if (!fileExt.equals("jpg") && !fileExt.equals("jpeg") && !fileExt.equals("png")) {
            request.setAttribute("message", "Only JPG and PNG files are allowed.");
            request.getRequestDispatcher("profile.jsp").forward(request, response);
            return;
        }

        // Đổi tên tránh trùng
        String savedFileName = "avatar_" + user.getId() + "_" + System.currentTimeMillis() + "." + fileExt;

        // Tạo thư mục uploads nếu chưa có
        String uploadPath = getServletContext().getRealPath("") + File.separator + "uploads";
        File uploadDir = new File(uploadPath);
        if (!uploadDir.exists()) {
            uploadDir.mkdir();
        }

        // Lưu file
        part.write(uploadPath + File.separator + savedFileName);

        // Cập nhật DB và session
        UserDAO dao = new UserDAO();
        dao.updateAvatar(user.getId(), savedFileName);
        user.setAvatar(savedFileName);
        session.setAttribute("x", user);

        response.sendRedirect("profile.jsp");
    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
