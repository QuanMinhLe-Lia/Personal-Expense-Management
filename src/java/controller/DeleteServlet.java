/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import dal.ExpenseDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;
import model.Expense;
import model.User;

/**
 *
 * @author HP
 */
public class DeleteServlet extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet DeleteServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet DeleteServlet at " + request.getContextPath() + "</h1>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        User user = (session != null) ? (User) session.getAttribute("x") : null;
        if (user == null) {
            response.sendRedirect("login");
            return;
        }

        ExpenseDAO dao = new ExpenseDAO();

        // Lấy danh sách expense theo user
        List<Expense> expenses = dao.getExpensesByUserId(user.getId());
        request.setAttribute("expenses", expenses);

        // Nếu có param id thì lấy expense để confirm delete
        String idParam = request.getParameter("id");
        if (idParam != null) {
            try {
                int id = Integer.parseInt(idParam);
                Expense expense = dao.getById(id);
                if (expense != null && expense.getUserId() == user.getId()) {
                    request.setAttribute("expense", expense);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        request.getRequestDispatcher("delete.jsp").forward(request, response);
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

        ExpenseDAO dao = new ExpenseDAO();

        try {
            if (request.getParameter("deall") != null) {
                // Xóa tất cả expense của user
                dao.deleteAllExpensesByUserId(user.getId());
            } else if (request.getParameter("deone") != null) {
                // Xóa 1 expense cụ thể
                int id = Integer.parseInt(request.getParameter("id"));
                dao.deleteExpense(id);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        response.sendRedirect("delete"); // Quay lại chính trang delete
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
