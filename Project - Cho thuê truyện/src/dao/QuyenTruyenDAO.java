package dao;

import model.DauTruyen;
import model.QuyenTruyen;

import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class QuyenTruyenDAO extends DAO {
    public QuyenTruyenDAO() {
        super();
    }

    public QuyenTruyen timTruyenTheoMaVach(int maVach) {
        DauTruyen dauTruyen = new DauTruyen();
        QuyenTruyen quyenTruyen = new QuyenTruyen();
        String sql = "SELECT *" +
                "FROM tblQuyenTruyen q " +
                "JOIN tblDauTruyen d " +
                "ON q.tblDauTruyenmaDauTruyen = d.maDauTruyen " +
                "WHERE q.maVach = ?";
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, maVach);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                dauTruyen.setMaDauTruyen(rs.getInt("maDauTruyen"));
                dauTruyen.setTenTruyen(rs.getString("tenTruyen"));
                dauTruyen.setTacGia(rs.getString("tacGia"));
                dauTruyen.setNhaXuatBan(rs.getString("nhaXuatBan"));
                dauTruyen.setNamXuatBan(rs.getInt("namXuatBan"));
                dauTruyen.setGiaThueTheoNgay(rs.getFloat("giaThueTheoNgay"));
                dauTruyen.setTienCoc(rs.getFloat("tienCoc"));

                quyenTruyen.setMaVach(rs.getInt("maVach"));
                quyenTruyen.setTapSo(rs.getInt("tapSo"));
                quyenTruyen.setGhiChu(rs.getString("ghiChu"));
                quyenTruyen.setDauTruyen(dauTruyen);
            }

        }
        catch (Exception e) {
            e.printStackTrace();
        }
        return quyenTruyen;
    }
}
