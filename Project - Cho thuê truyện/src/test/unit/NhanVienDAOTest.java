package test.unit;

import dao.NhanVienDAO;
import model.NhanVien;
import org.junit.Assert;
import org.junit.Test;

public class NhanVienDAOTest {
    NhanVienDAO nhanVienDAO = new NhanVienDAO();

    @Test
    public void testDangNhapThanhCong() {
        NhanVien nv = new NhanVien();
        nv.setTaiKhoan("a");
        nv.setMatKhau("a@123");

        boolean result = nhanVienDAO.kiemTraDangNhap(nv);

        Assert.assertTrue(result);
        Assert.assertNotNull(nv.getTen());
        Assert.assertNotNull(nv.getVaiTro());
        return;
    }

    @Test
    public void testDangNhapSaiMatKhau() {
        NhanVien nv = new NhanVien();
        nv.setTaiKhoan("a");
        nv.setMatKhau("sai");

        boolean result = nhanVienDAO.kiemTraDangNhap(nv);

        Assert.assertFalse(result);
        return;
    }

    @Test
    public void testTaiKhoanKhongTonTai() {
        NhanVien nv = new NhanVien();
        nv.setTaiKhoan("khongtontai");
        nv.setMatKhau("a@123");

        boolean result = nhanVienDAO.kiemTraDangNhap(nv);

        Assert.assertFalse(result);
        return;
    }
}
