package main;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import static main.DatabaseConnection.getConnection;

public class AssignmentDAO {
    public List<Assignment> getAllAssignments() {
        List<Assignment> assignments = new ArrayList<>();
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;

        try {
            conn = DatabaseConnection.getConnection();

            if(conn != null) {
                stmt = conn.createStatement();
                rs = stmt.executeQuery("SELECT * FROM T_ASSIGNMENT");
                while (rs.next()) {
                    java.util.Date createAt = new java.util.Date(rs.getDate("Create_at").getTime());
                    Assignment assignment = new Assignment(
                            rs.getInt("id"),
                            rs.getString("Assignment_name"),
                            rs.getString("student_name"),
                            rs.getString("content"),
                            createAt
                    );
                    assignments.add(assignment);
                }
            }
        } catch(SQLException e) {
            System.out.println(e.getMessage());
        } finally {
            DatabaseConnectionManager.closeConnection(conn, stmt, rs);
        }
        return assignments;
    }

    public List<Assignment> searchByStudentName(String studentName){
        List<Assignment> assignments = new ArrayList<>();
        Connection conn = null;
        Statement stmt = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn = DatabaseConnection.getConnection();

            if (conn != null) {
                String sql = "SELECT * FROM T_ASSIGNMENT WHERE Student_name LIKE ?";
                pstmt = conn.prepareStatement(sql);
                pstmt.setString(1, "%" + studentName + "%");
                rs = pstmt.executeQuery();

                while (rs.next()) {
                    java.util.Date createAt = new java.util.Date(rs.getDate("Create_at").getTime());
                    Assignment assignment = new Assignment(
                            rs.getInt("id"),
                            rs.getString("Assignment_name"),
                            rs.getString("student_name"),
                            rs.getString("content"),
                            createAt
                    );
                    assignments.add(assignment);
                }
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        } finally {
            DatabaseConnectionManager.closeConnection(conn, stmt, rs);
        }
        return assignments;
    }

    public static boolean addAssignMent(Assignment assignment) {
        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            conn = DatabaseConnection.getConnection();

            if(conn != null) {
                String sql = "INSERT INTO T_ASSIGNMENT(Id, Assignment_name, Student_name, content, Create_at) VALUES(?, ?, ?, ?, ?)";
                pstmt = conn.prepareStatement(sql);
                pstmt.setInt(1, assignment.getId());
                pstmt.setString(2, assignment.getAssignmentName());
                pstmt.setString(3, assignment.getStudentName());
                pstmt.setString(4, assignment.getContent());
                pstmt.setDate(5, new java.sql.Date(assignment.getCreateAt().getTime()));

                int rowAffected = pstmt.executeUpdate();
                return rowAffected > 0;
            }
            return false;
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        } finally {
            DatabaseConnectionManager.closeConnection(conn, pstmt, null);
        }
    }

    public boolean updateAssignment(int Id, Assignment assignment) {
        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            conn = DatabaseConnection.getConnection();

            if(conn != null) {
                String sql = "UPDATE T_ASSIGNMENT SET Assignment_name = ?, Student_name = ?, content = ?, Created_at = ? WHERE Id = ?";
                pstmt = conn.prepareStatement(sql);
                pstmt.setString(1, assignment.getAssignmentName());
                pstmt.setString(2, assignment.getStudentName());
                pstmt.setString(3, assignment.getContent());
                pstmt.setDate(5, new java.sql.Date(assignment.getCreateAt().getTime()));

                int rowAffected = pstmt.executeUpdate();
                return rowAffected > 0;
            }
            return false;
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        } finally {
            DatabaseConnectionManager.closeConnection(conn, pstmt, null);
        }
    }

    public boolean deleteAssignment(int Id) {
        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            conn = DatabaseConnection.getConnection();

            if(conn != null) {
                String sql = "DELETE FROM T_ASSIGNMENT WHERE Id = ?";
                pstmt = conn.prepareStatement(sql);
                pstmt.setInt(1, Id);

                int rowAffected = pstmt.executeUpdate();
                return rowAffected > 0;
            }
            return false;
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        } finally {
            DatabaseConnectionManager.closeConnection(conn, pstmt, null);
        }
    }

    public static void exportData() {
        List<Assignment> assignments = new ArrayList<>();

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("ASSIGNMENT.bat"))) {
            assignments = (List<Assignment>) ois.readObject();
            for (Assignment assignment : assignments) {
                addAssignMent(assignment);
            }
            System.out.println("OK");
        } catch (IOException | ClassNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void clearData() {
        Connection conn = null;
        Statement stmt = null;

        try {
            conn = DatabaseConnection.getConnection();

            if(conn != null ) {
                stmt = conn.createStatement();
                stmt.executeUpdate("DELETE FROM T_ASSIGNMENT");
                System.out.println("OK");
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        } finally {
            DatabaseConnectionManager.closeConnection(conn, stmt, null);
        }
    }

    @SuppressWarnings("unchecked")
    public static void importData() {
        List<Assignment> assignments = new ArrayList<>();

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("ASSIGNMENT.bat"))) {
            assignments = (List<Assignment>) ois.readObject();
            for (Assignment assignment : assignments) {
                addAssignMent(assignment);
            }
        } catch (IOException | ClassNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }
}
