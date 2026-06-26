package dao;

import model.DanhMucLoi;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class DanhMucLoiDAO extends DAO{
    public DanhMucLoiDAO() {
        super();
    }

    public ArrayList<DanhMucLoi> layDanhMucLoi() {
        ArrayList<DanhMucLoi> dsDanhMucLoi = new ArrayList<>();
        String sql = "SELECT * FROM tblDanhMucLoi";
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                DanhMucLoi danhMucLoi = new DanhMucLoi();
                danhMucLoi.setMaLoi(rs.getInt("maLoi"));
                danhMucLoi.setTenLoi(rs.getString("tenLoi"));
                danhMucLoi.setMoTaLoi(rs.getString("moTaLoi"));
                dsDanhMucLoi.add(danhMucLoi);
            }
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        return dsDanhMucLoi;
    }

    public boolean themDanhMucLoi(DanhMucLoi danhMucLoi) {
        String sql = "INSERT INTO tblDanhMucLoi (tenLoi, moTaLoi) VALUES (?, ?)";
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, danhMucLoi.getTenLoi());
            ps.setString(2, danhMucLoi.getMoTaLoi());
            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}
