package dao;

import model.TaiSanCoc;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class TaiSanCocDAO extends DAO{
    public TaiSanCocDAO() {
        super();
    }

    public ArrayList<TaiSanCoc> layDSTaiSanCoc() {
        ArrayList<TaiSanCoc> dsTSCoc = new ArrayList<>();
        String sql = "SELECT * FROM tblTaiSanCoc";
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                TaiSanCoc taiSanCoc = new TaiSanCoc();
                taiSanCoc.setMaTaiSan(rs.getInt("maTaiSan"));
                taiSanCoc.setLoaiTaiSan(rs.getString("loaiTaiSan"));
                taiSanCoc.setGiaTriQuyDoi(rs.getFloat("giaTriQuyDoi"));
                dsTSCoc.add(taiSanCoc);
            }
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        return dsTSCoc;
    }

    public boolean themTSCoc(TaiSanCoc taiSanCoc) {
        String sql = "INSERT INTO tblTaiSanCoc (loaiTaiSan, giaTriQuyDoi) VALUES (?, ?)";
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, taiSanCoc.getLoaiTaiSan());
            ps.setFloat(2, taiSanCoc.getGiaTriQuyDoi());
            int rowsInserted = ps.executeUpdate();
            return rowsInserted > 0;
        }
        catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
