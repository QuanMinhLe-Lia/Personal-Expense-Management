/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dal;

import java.sql.*;
import java.util.*;
import model.Expense;
import java.sql.Date;

public class ExpenseDAO extends MyDAO {

    public List<Expense> getExpensesByUser(int userId) {
        List<Expense> list = new ArrayList<>();
        String query = "SELECT * FROM Expenses WHERE UserID = ?";
        try (Connection conn = DBContext.getConnection(); PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, userId);
            rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Expense(
                        rs.getInt("ExpenseID"),
                        rs.getDouble("Amount"),
                        rs.getString("Type"),
                        rs.getString("Category"),
                        rs.getString("Note"),
                        rs.getDate("Date"),
                        rs.getInt("UserID")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public void insertExpense(Expense e) {
        String query = "INSERT INTO Expenses (Amount, Type, Category, Note, Date, UserID) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBContext.getConnection(); PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setDouble(1, e.getAmount());
            ps.setString(2, e.getType());
            ps.setString(3, e.getCategory());
            ps.setString(4, e.getNote());
            ps.setDate(5, e.getDate());
            ps.setInt(6, e.getUserId());
            ps.executeUpdate();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public Expense getExpenseById(int expenseId) {
        String query = "SELECT * FROM Expenses WHERE ExpenseID = ?";
        try (Connection conn = DBContext.getConnection(); PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, expenseId);
            rs = ps.executeQuery();
            if (rs.next()) {
                return new Expense(
                        rs.getInt("ExpenseID"),
                        rs.getDouble("Amount"),
                        rs.getString("Type"),
                        rs.getString("Category"),
                        rs.getString("Note"),
                        rs.getDate("Date"),
                        rs.getInt("UserID")
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public void updateExpense(Expense e) {
        String query = "UPDATE Expenses SET Amount=?, Type=?, Category=?, Note=?, Date=? WHERE ExpenseID=?";
        try (Connection conn = DBContext.getConnection(); PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setDouble(1, e.getAmount());
            ps.setString(2, e.getType());
            ps.setString(3, e.getCategory());
            ps.setString(4, e.getNote());
            ps.setDate(5, new java.sql.Date(e.getDate().getTime()));
            ps.setInt(6, e.getExpenseId());
            ps.executeUpdate();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public void deleteExpense(int expenseId) {
        String query = "DELETE FROM Expenses WHERE ExpenseID = ?";
        try (Connection conn = DBContext.getConnection(); PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, expenseId);
            ps.executeUpdate();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public double getTotalIncome(int userId) {
        String query = "SELECT SUM(Amount) AS Total FROM Expenses WHERE UserID = ? AND Type = 'Income'";
        try (Connection conn = DBContext.getConnection(); PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, userId);
            rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getDouble("Total");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0.0;
    }

    public double getTotalExpense(int userId) {
        String query = "SELECT SUM(Amount) AS Total FROM Expenses WHERE UserID = ? AND Type = 'Expense'";
        try (Connection conn = DBContext.getConnection(); PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, userId);
            rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getDouble("Total");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0.0;
    }

    public double getTotalByType(int userId, String type) {
        double total = 0;
        String query = "SELECT SUM(Amount) FROM Expenses WHERE UserID = ? AND Type = ?";
        try (Connection conn = DBContext.getConnection(); PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, userId);
            ps.setString(2, type);
            rs = ps.executeQuery();
            if (rs.next()) {
                total = rs.getDouble(1);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return total;
    }

    public void insert(Expense e) {
        String query = "INSERT INTO Expenses(UserID, Amount, Type, Category, Note, Date) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBContext.getConnection(); PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, e.getUserId());
            ps.setDouble(2, e.getAmount());
            ps.setString(3, e.getType());
            ps.setString(4, e.getCategory());
            ps.setString(5, e.getNote());
            ps.setDate(6, new java.sql.Date(e.getDate().getTime()));
            ps.executeUpdate();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public void update(Expense e) {
        String query = "UPDATE Expenses SET Amount=?, Type=?, Category=?, Note=?, Date=? WHERE ExpenseID=?";
        try (Connection conn = DBContext.getConnection(); PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setDouble(1, e.getAmount());
            ps.setString(2, e.getType());
            ps.setString(3, e.getCategory());
            ps.setString(4, e.getNote());
            ps.setDate(5, new java.sql.Date(e.getDate().getTime()));
            ps.setInt(6, e.getExpenseId());
            ps.executeUpdate();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public void delete() {
        String query = "DELETE FROM Expenses";
        try (Connection conn = DBContext.getConnection(); PreparedStatement ps = conn.prepareStatement(query)) {
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public void deleteAllExpensesByUserId(int userId) {
    String query = "DELETE FROM Expenses WHERE UserID = ?";
    try (Connection conn = DBContext.getConnection(); PreparedStatement ps = conn.prepareStatement(query)) {
        ps.setInt(1, userId);
        ps.executeUpdate();
    } catch (Exception ex) {
        ex.printStackTrace();
    }
}


    public Expense getById(int id) {
        String query = "SELECT * FROM Expenses WHERE ExpenseID = ?";
        try (Connection conn = DBContext.getConnection(); PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, id);
            rs = ps.executeQuery();
            if (rs.next()) {
                return new Expense(
                        rs.getInt("ExpenseID"),
                        rs.getDouble("Amount"),
                        rs.getString("Type"),
                        rs.getString("Category"),
                        rs.getString("Note"),
                        rs.getDate("Date"),
                        rs.getInt("UserID")
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<Expense> getExpensesByUserId(int userId) {
        List<Expense> list = new ArrayList<>();
        String query = "SELECT * FROM Expenses WHERE UserID=?";
        try (Connection conn = DBContext.getConnection(); PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, userId);
            rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Expense(
                        rs.getInt("ExpenseID"),
                        rs.getDouble("Amount"),
                        rs.getString("Type"),
                        rs.getString("Category"),
                        rs.getString("Note"),
                        rs.getDate("Date"),
                        rs.getInt("UserID")
                ));
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return list;
    }

    public List<Expense> searchByCategory(int userId, String category) {
        List<Expense> expenses = new ArrayList<>();
        String xSql = "SELECT * FROM Expenses WHERE UserID = ? AND Category LIKE ?";

        try (Connection conn = DBContext.getConnection(); PreparedStatement ps = conn.prepareStatement(xSql)) {

            ps.setInt(1, userId); // tìm theo UserID đúng
            ps.setString(2, "%" + category + "%"); // tìm Category LIKE %category%

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Expense e = new Expense(
                            rs.getInt("ExpenseID"),
                            rs.getDouble("Amount"),
                            rs.getString("Type"),
                            rs.getString("Category"),
                            rs.getString("Note"),
                            rs.getDate("Date"),
                            rs.getInt("UserID")
                    );
                    expenses.add(e);
                }
            }
        } catch (SQLException e) {
            System.err.println("Error searching expenses by category: " + e.getMessage());
            e.printStackTrace();
        }

        return expenses;
    }
}
