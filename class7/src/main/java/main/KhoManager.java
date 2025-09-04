package main;

import java.sql.*;

public class KhoManager {
    public static boolean insertKho(Kho kho) {
        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            conn = DatabaseConnection.getConnection();

            if (conn != null) {
                String sql = "INSERT INTO T_KHO (ten_hang, so_luong, don_gia, tri_gia, thue, cuoc_chuyen_hoan, cong) " +
                        "VALUES (?, ?, ?, ?, ?, ?, ?)";
                pstmt = conn.prepareStatement(sql);
                pstmt.setString(1, kho.getTenHang());
                pstmt.setInt(2, kho.getSoLuong());
                pstmt.setDouble(3, kho.getDonGia());
                pstmt.setDouble(4, kho.getTriGia());
                pstmt.setDouble(5, kho.getThue());
                pstmt.setDouble(6, kho.getCuocChuyenTro());
                pstmt.setDouble(7, kho.getCong());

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

    public static void queryAll() {
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;

        try {
            conn = DatabaseConnection.getConnection();

            if (conn != null) {
                stmt = conn.createStatement();
                rs = stmt.executeQuery("SELECT * FROM T_KHO");

                while (rs.next()) {
                    System.out.println("Kho{tenHang='" + rs.getString("ten_hang") + '\'' +
                            ", soLuong=" + rs.getInt("so_luong") +
                            ", donGia=" + rs.getDouble("don_gia") +
                            ", triGia=" + rs.getDouble("tri_gia") +
                            ", thue=" + rs.getDouble("thue") +
                            ", cuocChuyenHoan=" + rs.getDouble("cuoc_chuyen_hoan") +
                            ", cong=" + rs.getDouble("cong") + '}');
                }
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        } finally {
            DatabaseConnectionManager.closeConnection(conn, stmt, rs);
        }
    }

    public static String findMaxTriGia() {
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;

        try {
            conn = DatabaseConnection.getConnection();
            stmt = conn.createStatement();
            rs = stmt.executeQuery("SELECT TOP 1 tenHang FROM T_KHO ORDER BY tri_gia DESC");

            if (rs.next()) {
                return rs.getString("ten_hang");
            }
            return "not found";
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return "not found";
        } finally {
            DatabaseConnectionManager.closeConnection(conn, stmt, rs);
        }
    }

    public static String findMinTriGia() {
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;

        try {
            conn = DatabaseConnection.getConnection();
            stmt = conn.createStatement();
            rs = stmt.executeQuery("SELECT TOP 1 tenHang FROM T_KHO ORDER BY tri_gia ASC");

            if (rs.next()) {
                return rs.getString("ten_hang");
            }
            return "not found";
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return "not found";
        } finally {
            DatabaseConnectionManager.closeConnection(conn, stmt, rs);
        }
    }

    public static String findMaxCuocChuyenTro() {
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;

        try {
            conn = DatabaseConnection.getConnection();
            stmt = conn.createStatement();
            rs = stmt.executeQuery("SELECT TOP 1 tenHang FROM T_KHO ORDER BY cuoc_chuyen_tro DESC");

            if (rs.next()) {
                return rs.getString("ten_hang");
            }
            return "not found";
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return "not found";
        } finally {
            DatabaseConnectionManager.closeConnection(conn, stmt, rs);
        }
    }

    public static String findMinCuocChuyenTro() {
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;

        try {
            conn = DatabaseConnection.getConnection();
            stmt = conn.createStatement();
            rs = stmt.executeQuery("SELECT TOP 1 tenHang FROM T_KHO ORDER BY tri_gia ASC");

            if (rs.next()) {
                return rs.getString("ten_hang");
            }
            return "not found";
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return "not found";
        } finally {
            DatabaseConnectionManager.closeConnection(conn, stmt, rs);
        }
    }
}
