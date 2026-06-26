package dao;

import model.ChiTietLoi;
import model.ChiTietPhieuMuon;
import model.ChiTietTaiSanCoc;
import model.PhieuMuon;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class PhieuMuonDAO extends DAO {
    public PhieuMuonDAO() {
        super();
    }

    public boolean luuPhieuMuon(PhieuMuon phieuMuon) {
        String sqlPhieuMuon = "INSERT INTO tblPhieuMuon (ngayMuon, ghiChu, tblNhanVienmaNV, tblKhachHangmaKH) VALUES (?, ?, ?, ?)";
        String sqlChiTietPhieuMuon = "INSERT INTO tblChiTietPhieuMuon (giaThueLucMuon, hanTra, ghiChu, tblPhieuMuonmaPhieuMuon, tblQuyenTruyenmaVach) VALUES (?, ?, ?, ?, ?)";
        String sqlChiTietLoi = "INSERT INTO tblChiTietLoi (viTriLoi, moTaChiTiet, ghiChu, tblChiTietPhieuMuonmaCTPM, tblDanhMucLoimaLoi) VALUES (?, ?, ?, ?, ?)";
        String sqlChiTietTaiSanCoc = "INSERT INTO tblChiTietTaiSanCoc (moTaChiTiet, tinhTrangLucNhan, giaTriQuyDoi, ghiChu, tblPhieuMuonmaPhieuMuon, tblTaiSanCocmaTaiSan) VALUES (?, ?, ?, ?, ?, ?)";

        try {
            con.setAutoCommit(false);

            PreparedStatement psPhieuMuon = con.prepareStatement(sqlPhieuMuon, Statement.RETURN_GENERATED_KEYS);
            psPhieuMuon.setDate(1, Date.valueOf(phieuMuon.getNgayMuon()));
            psPhieuMuon.setString(2, phieuMuon.getGhiChu());
            psPhieuMuon.setInt(3, phieuMuon.getNhanVien().getMaNV());
            psPhieuMuon.setInt(4, phieuMuon.getKhachHang().getMaKH());
            psPhieuMuon.executeUpdate();

            ResultSet rsPhieuMuon = psPhieuMuon.getGeneratedKeys();
            if (!rsPhieuMuon.next()) {
                con.rollback();
                return false;
            }

            int maPhieuMuon = rsPhieuMuon.getInt(1);
            phieuMuon.setMaPhieuMuon(maPhieuMuon);

            PreparedStatement psChiTietPhieuMuon = con.prepareStatement(sqlChiTietPhieuMuon, Statement.RETURN_GENERATED_KEYS);
            PreparedStatement psChiTietLoi = con.prepareStatement(sqlChiTietLoi);

            for (ChiTietPhieuMuon chiTietPhieuMuon : phieuMuon.getDsChiTietPhieuMuon()) {
                psChiTietPhieuMuon.setFloat(1, chiTietPhieuMuon.getGiaThueLucMuon());
                psChiTietPhieuMuon.setDate(2, Date.valueOf(chiTietPhieuMuon.getHanTra()));
                psChiTietPhieuMuon.setString(3, chiTietPhieuMuon.getGhiChu());
                psChiTietPhieuMuon.setInt(4, maPhieuMuon);
                psChiTietPhieuMuon.setInt(5, chiTietPhieuMuon.getQuyenTruyen().getMaVach());
                psChiTietPhieuMuon.executeUpdate();

                ResultSet rsChiTietPhieuMuon = psChiTietPhieuMuon.getGeneratedKeys();
                if (!rsChiTietPhieuMuon.next()) {
                    con.rollback();
                    return false;
                }

                int maCTPM = rsChiTietPhieuMuon.getInt(1);
                chiTietPhieuMuon.setMaCTPM(maCTPM);

                for (ChiTietLoi chiTietLoi : chiTietPhieuMuon.getDsChiTietLoi()) {
                    psChiTietLoi.setString(1, chiTietLoi.getViTriLoi());
                    psChiTietLoi.setString(2, chiTietLoi.getMoTaChiTiet());
                    psChiTietLoi.setString(3, chiTietLoi.getGhiChu());
                    psChiTietLoi.setInt(4, maCTPM);
                    psChiTietLoi.setInt(5, chiTietLoi.getDanhMucLoi().getMaLoi());
                    psChiTietLoi.executeUpdate();
                }
            }

            PreparedStatement psChiTietTaiSanCoc = con.prepareStatement(sqlChiTietTaiSanCoc);
            for (ChiTietTaiSanCoc chiTietTaiSanCoc : phieuMuon.getDsChiTietTaiSanCoc()) {
                psChiTietTaiSanCoc.setString(1, chiTietTaiSanCoc.getMoTaChiTiet());
                psChiTietTaiSanCoc.setString(2, chiTietTaiSanCoc.getTinhTrangKhiNhan());
                psChiTietTaiSanCoc.setFloat(3, chiTietTaiSanCoc.getGiaTriQuyDoi());
                psChiTietTaiSanCoc.setString(4, chiTietTaiSanCoc.getGhiChu());
                psChiTietTaiSanCoc.setInt(5, maPhieuMuon);
                psChiTietTaiSanCoc.setInt(6, chiTietTaiSanCoc.getTaiSanCoc().getMaTaiSan());
                psChiTietTaiSanCoc.executeUpdate();
            }

            con.commit();
            return true;
        }
        catch (Exception e) {
            try {
                con.rollback();
            }
            catch (Exception rollbackException) {
                rollbackException.printStackTrace();
            }
            e.printStackTrace();
            return false;
        }
        finally {
            try {
                con.setAutoCommit(true);
            }
            catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
