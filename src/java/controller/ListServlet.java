/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import dal.ExpenseDAO;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.util.ArrayList;
import java.util.List;
import model.Expense;
import model.User;

/**
 *
 * @author HP
 */
public class ListServlet extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet ListServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet ListServlet at " + request.getContextPath() + "</h1>");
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
        List<Expense> expenses = dao.getExpensesByUserId(user.getId());

        request.setAttribute("expenses", expenses);
        request.getRequestDispatcher("list.jsp").forward(request, response);                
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

        String category = request.getParameter("cate");
        ExpenseDAO dao = new ExpenseDAO();
        List<Expense> list = null;

        try {
            if (category == null || category.trim().isEmpty()) {
                // Hiển thị tất cả expense của user
                list = dao.getExpensesByUserId(user.getId());
            } else {
                // Tìm kiếm expense theo category của user
                list = dao.searchByCategory(user.getId(), category);
            }
            request.setAttribute("expenses", list);
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("expenses", new ArrayList<>());
        }
        request.getRequestDispatcher("list.jsp").forward(request, response);        
    }
    
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
