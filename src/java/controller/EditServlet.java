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
import jakarta.servlet.http.HttpSession;
import model.Expense;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.List;
import model.User;

/**
 *
 * @author HP
 */
public class EditServlet extends HttpServlet {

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
            out.println("<title>Servlet EditServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet EditServlet at " + request.getContextPath() + "</h1>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        User user = (session != null) ? (User) session.getAttribute("x") : null;
        if (user == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        ExpenseDAO dao = new ExpenseDAO();
        List<Expense> expenses = null;

        expenses = dao.getExpensesByUserId(user.getId());
        request.setAttribute("expenses", expenses);

        // nếu có param id, load expense cho form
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

        request.getRequestDispatcher("edit.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            int expenseId = Integer.parseInt(request.getParameter("expenseId"));
            double amount = Double.parseDouble(request.getParameter("amount"));
            String type = request.getParameter("type");
            String category = request.getParameter("category");
            String note = request.getParameter("note");
            java.util.Date date = new SimpleDateFormat("yyyy-MM-dd").parse(request.getParameter("date"));

            // userId ko đổi -> dùng 0, hoặc bạn có thể get lại từ db (tuỳ logic bạn)
            Expense e = new Expense(expenseId, amount, type, category, note, new java.sql.Date(date.getTime()), 0);
            ExpenseDAO dao = new ExpenseDAO();
            Expense current = dao.getById(expenseId);

            if (current != null) {
                // TÁCH các từ trong ghi chú hiện tại (để kiểm tra chữ cái ở cuối)
                String[] parts = current.getNote().trim().split(" ");
                int countAlphabet = 0;

                // ĐẾM số chữ cái hoa liên tiếp từ cuối ghi chú trở lại (A-Z)
                for (int i = parts.length - 1; i >= 0; i--) {
                    String part = parts[i].trim();
                    if (part.length() == 1 && Character.isUpperCase(part.charAt(0)) && part.charAt(0) >= 'A' && part.charAt(0) <= 'Z') {
                        countAlphabet++;  // tăng số lần đã thêm chữ cái
                    } else {
                        break; // dừng lại khi gặp phần không phải chữ cái đơn
                    }
                }

                // TÍNH chữ cái tiếp theo cần thêm (dựa theo số đã thêm trước đó)
                char nextChar = (char) ('A' + countAlphabet);
                if (nextChar <= 'Z') {
                    note = note + " " + nextChar;  // GẮN chữ cái tiếp theo vào cuối ghi chú
                }
            }

            // TẠO đối tượng mới đã cập nhật và lưu lại vào DB
            Expense updated = new Expense(expenseId, amount, type, category, note, new java.sql.Date(date.getTime()), 0);
            dao.updateExpense(updated);

            // Quay lại trang edit sau khi cập nhật
            response.sendRedirect("edit");

        } catch (Exception ex) {
            ex.printStackTrace();
            response.sendRedirect("edit");  // Nếu lỗi thì vẫn quay về trang edit
        }
        
        //cũ không thêm ABC...
//            dao.updateExpense(e);
//
//            // sau khi update, quay lại chính trang edit
//            response.sendRedirect("edit");
//
//        } catch (Exception ex) {
//            ex.printStackTrace();
//            response.sendRedirect("edit");  // quay lại edit để user thử lại
//        }

    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
