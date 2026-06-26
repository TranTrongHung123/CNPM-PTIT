package dao;

import model.KhachHang;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;

public class KhachHangDAO extends DAO {
    public KhachHangDAO() {
        super();
    }

    public ArrayList<KhachHang> timKHTheoTen(String tenKH) {
        ArrayList<KhachHang> listKH = new ArrayList<>();
        String sql = "SELECT * FROM tblKhachHang WHERE ten LIKE ?";
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, "%" + tenKH + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                KhachHang khachHang = new KhachHang();
                khachHang.setMaKH(rs.getInt("maKH"));
                khachHang.setTen(rs.getString("ten"));
                khachHang.setDiaChi(rs.getString("diaChi"));
                khachHang.setSdt(rs.getString("sdt"));
                khachHang.setEmail(rs.getString("email"));
                khachHang.setGhiChu(rs.getString("ghiChu"));
                listKH.add(khachHang);
            }
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        return listKH;
    }

    public boolean themKH(KhachHang khachHang) {
        String sql = "INSERT INTO tblKhachHang (ten, diaChi, sdt, email, ghiChu) VALUES (?, ?, ?, ?, ?)";
        try {
            PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, khachHang.getTen());
            ps.setString(2, khachHang.getDiaChi());
            ps.setString(3, khachHang.getSdt());
            ps.setString(4, khachHang.getEmail());
            ps.setString(5, khachHang.getGhiChu());
            int rowsInserted = ps.executeUpdate();
            if (rowsInserted > 0) {
                ResultSet rs = ps.getGeneratedKeys();
                if (rs.next()) {
                    khachHang.setMaKH(rs.getInt(1));
                }
            }
            return rowsInserted > 0;
        }
        catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
