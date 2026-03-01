package qlns.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import qlns.model.NhanVien;

public class NhanVienDAO {

    public NhanVienDAO() {
        taoBangNeuChuaCo();
    }

    private void taoBangNeuChuaCo() {
        String sql = "CREATE TABLE IF NOT EXISTS nhan_vien (" +
                "ma_nv VARCHAR(50) PRIMARY KEY," +
                "ho_ten VARCHAR(100)," +
                "que_quan VARCHAR(100)," +
                "ngay_sinh DATE," +
                "gioi_tinh VARCHAR(10)," +
                "chuc_vu VARCHAR(100)," +
                "phong_ban VARCHAR(100)," +
                "luong DOUBLE" +
                ")";
        try (Connection conn = Database.ketNoi();
                Statement stmt = conn.createStatement()) {
            stmt.executeUpdate(sql);
        } catch (SQLException e) {
            System.out.println("Lỗi tạo bảng: " + e.getMessage());
        }
    }

    public List<NhanVien> layTatCa() {
        List<NhanVien> dsNhanVien = new ArrayList<>();
        String sql = "SELECT * FROM nhan_vien";
        try (Connection conn = Database.ketNoi();
                PreparedStatement stmt = conn.prepareStatement(sql);
                ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                NhanVien nv = new NhanVien(
                        rs.getString("ma_nv"),
                        rs.getString("ho_ten"),
                        rs.getString("que_quan"),
                        rs.getDate("ngay_sinh"),
                        rs.getString("gioi_tinh"),
                        rs.getString("chuc_vu"),
                        rs.getString("phong_ban"),
                        rs.getDouble("luong"));
                dsNhanVien.add(nv);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return dsNhanVien;
    }

    public boolean them(NhanVien nv) {
        String sql = "INSERT INTO nhan_vien (ma_nv, ho_ten, que_quan, ngay_sinh, gioi_tinh, chuc_vu, phong_ban, luong) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = Database.ketNoi();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, nv.getMaNV());
            stmt.setString(2, nv.getHoTen());
            stmt.setString(3, nv.getQueQuan());
            stmt.setDate(4, nv.getNgaySinh() != null ? new java.sql.Date(nv.getNgaySinh().getTime()) : null);
            stmt.setString(5, nv.getGioiTinh());
            stmt.setString(6, nv.getChucVu());
            stmt.setString(7, nv.getPhongBan());
            stmt.setDouble(8, nv.getLuong());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean capNhat(NhanVien nv) {
        String sql = "UPDATE nhan_vien SET ho_ten = ?, que_quan = ?, ngay_sinh = ?, gioi_tinh = ?, chuc_vu = ?, phong_ban = ?, luong = ? WHERE ma_nv = ?";
        try (Connection conn = Database.ketNoi();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, nv.getHoTen());
            stmt.setString(2, nv.getQueQuan());
            stmt.setDate(3, nv.getNgaySinh() != null ? new java.sql.Date(nv.getNgaySinh().getTime()) : null);
            stmt.setString(4, nv.getGioiTinh());
            stmt.setString(5, nv.getChucVu());
            stmt.setString(6, nv.getPhongBan());
            stmt.setDouble(7, nv.getLuong());
            stmt.setString(8, nv.getMaNV());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean xoa(String maNV) {
        String sql = "DELETE FROM nhan_vien WHERE ma_nv = ?";
        try (Connection conn = Database.ketNoi();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, maNV);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public List<NhanVien> timKiem(String maNV, String queQuan) {
        List<NhanVien> dsNhanVien = new ArrayList<>();
        StringBuilder sql = new StringBuilder("SELECT * FROM nhan_vien WHERE 1=1");

        if (maNV != null && !maNV.trim().isEmpty()) {
            sql.append(" AND ma_nv LIKE ?");
        }
        if (queQuan != null && !queQuan.trim().isEmpty()) {
            sql.append(" AND que_quan = ?");
        }

        try (Connection conn = Database.ketNoi();
                PreparedStatement stmt = conn.prepareStatement(sql.toString())) {

            int pIndex = 1;
            if (maNV != null && !maNV.trim().isEmpty()) {
                stmt.setString(pIndex++, "%" + maNV.trim() + "%");
            }
            if (queQuan != null && !queQuan.trim().isEmpty()) {
                stmt.setString(pIndex++, queQuan.trim());
            }

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    NhanVien nv = new NhanVien(
                            rs.getString("ma_nv"),
                            rs.getString("ho_ten"),
                            rs.getString("que_quan"),
                            rs.getDate("ngay_sinh"),
                            rs.getString("gioi_tinh"),
                            rs.getString("chuc_vu"),
                            rs.getString("phong_ban"),
                            rs.getDouble("luong"));
                    dsNhanVien.add(nv);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return dsNhanVien;
    }
}
