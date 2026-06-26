package test.unit;

import dao.DAO;
import dao.KhachHangDAO;
import model.KhachHang;
import org.junit.After;
import org.junit.Assert;
import org.junit.Test;

import java.sql.PreparedStatement;
import java.util.ArrayList;

public class KhachHangDAOTest {
    KhachHangDAO khdao = new KhachHangDAO();
    int maKhachHangMoi = 0;

    @After
    public void xoa() throws Exception {
        if (maKhachHangMoi > 0) {
            String sql = "DELETE FROM tblKhachHang WHERE maKH = ?";
            PreparedStatement ps = DAO.con.prepareStatement(sql);
            ps.setInt(1, maKhachHangMoi);
            ps.executeUpdate();
        }
    }

    @Test
    public void testTimThayKH() {
        ArrayList<KhachHang> result = khdao.timKHTheoTen("B");

        Assert.assertFalse(result.isEmpty());
        Assert.assertNotNull(result.get(0).getTen());
        Assert.assertNotNull(result.get(0).getSdt());
        return;
    }

    @Test
    public void testKhongTimThayKH() {
        ArrayList<KhachHang> result = khdao.timKHTheoTen("khach_hang_khong_ton_tai");

        Assert.assertTrue(result.isEmpty());
        return;
    }

    @Test
    public void testThemKHThanhCong() {
        KhachHang kh = new KhachHang();
        kh.setTen("Khach hang test");
        kh.setDiaChi("Ha Noi");
        kh.setSdt("0999999999");
        kh.setEmail("test@test.com");
        kh.setGhiChu("Du lieu test");

        boolean result = khdao.themKH(kh);
        maKhachHangMoi = kh.getMaKH();

        Assert.assertTrue(result);
        Assert.assertTrue(kh.getMaKH() > 0);
        return;
    }

    @Test
    public void testThemKHThatBai() {
        KhachHang kh = new KhachHang();
        kh.setTen("");
        kh.setDiaChi("Ha Noi");
        kh.setSdt("0999999999");
        kh.setEmail("test@test.com");
        kh.setGhiChu("Du lieu test");

        boolean result = khdao.themKH(kh);

        Assert.assertFalse(result);
        return;
    }
}
