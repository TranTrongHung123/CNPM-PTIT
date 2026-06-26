package model;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;

public class PhieuMuon implements Serializable {
    private int maPhieuMuon;
    private LocalDate ngayMuon;
    private String ghiChu;
    private NhanVien nhanVien;
    private KhachHang khachHang;
    private ArrayList<ChiTietTaiSanCoc> dsChiTietTaiSanCoc = new ArrayList<>();
    private ArrayList<ChiTietPhieuMuon> dsChiTietPhieuMuon = new ArrayList<>();

    public PhieuMuon() {
        super();
    }

    public PhieuMuon(int maPhieuMuon, LocalDate ngayMuon, String ghiChu, NhanVien nhanVien, KhachHang khachHang, ArrayList<ChiTietTaiSanCoc> dsChiTietTaiSanCoc, ArrayList<ChiTietPhieuMuon> dsChiTietPhieuMuon) {
        this.maPhieuMuon = maPhieuMuon;
        this.ngayMuon = ngayMuon;
        this.ghiChu = ghiChu;
        this.nhanVien = nhanVien;
        this.khachHang = khachHang;
        this.dsChiTietTaiSanCoc = dsChiTietTaiSanCoc;
        this.dsChiTietPhieuMuon = dsChiTietPhieuMuon;
    }

    public int getMaPhieuMuon() {
        return maPhieuMuon;
    }

    public void setMaPhieuMuon(int maPhieuMuon) {
        this.maPhieuMuon = maPhieuMuon;
    }

    public LocalDate getNgayMuon() {
        return ngayMuon;
    }

    public void setNgayMuon(LocalDate ngayMuon) {
        this.ngayMuon = ngayMuon;
    }

    public String getGhiChu() {
        return ghiChu;
    }

    public void setGhiChu(String ghiChu) {
        this.ghiChu = ghiChu;
    }

    public NhanVien getNhanVien() {
        return nhanVien;
    }

    public void setNhanVien(NhanVien nhanVien) {
        this.nhanVien = nhanVien;
    }

    public KhachHang getKhachHang() {
        return khachHang;
    }

    public void setKhachHang(KhachHang khachHang) {
        this.khachHang = khachHang;
    }

    public ArrayList<ChiTietTaiSanCoc> getDsChiTietTaiSanCoc() {
        return dsChiTietTaiSanCoc;
    }

    public void setDsChiTietTaiSanCoc(ArrayList<ChiTietTaiSanCoc> dsChiTietTaiSanCoc) {
        this.dsChiTietTaiSanCoc = dsChiTietTaiSanCoc;
    }

    public ArrayList<ChiTietPhieuMuon> getDsChiTietPhieuMuon() {
        return dsChiTietPhieuMuon;
    }

    public void setDsChiTietPhieuMuon(ArrayList<ChiTietPhieuMuon> dsChiTietPhieuMuon) {
        this.dsChiTietPhieuMuon = dsChiTietPhieuMuon;
    }
}
