package dao;

import model.NhanVien;

import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class NhanVienDAO extends DAO {
    public NhanVienDAO() {
        super();
    }

    public boolean kiemTraDangNhap(NhanVien nhanVien) {
        boolean result = false;
        String sql = "SELECT * FROM tblNhanVien WHERE taiKhoan = ? AND matKhau = ?";
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, nhanVien.getTaiKhoan());
            ps.setString(2, nhanVien.getMatKhau());
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                nhanVien.setMaNV(rs.getInt("maNV"));
                nhanVien.setTen(rs.getString("ten"));
                nhanVien.setVaiTro(rs.getString("vaiTro"));
                result = true;
            }
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        return result;
    }
}
