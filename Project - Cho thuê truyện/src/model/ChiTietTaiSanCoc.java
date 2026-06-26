package model;

import java.io.Serializable;

public class ChiTietTaiSanCoc implements Serializable {
    private int maCTTSC;
    private String moTaChiTiet;
    private String tinhTrangKhiNhan;
    private float giaTriQuyDoi;
    private String ghiChu;
    private TaiSanCoc taiSanCoc;

    public ChiTietTaiSanCoc() {
        super();
    }

    public ChiTietTaiSanCoc(String moTaChiTiet, String tinhTrangKhiNhan, float giaTriQuyDoi, String ghiChu, TaiSanCoc taiSanCoc) {
        this.moTaChiTiet = moTaChiTiet;
        this.tinhTrangKhiNhan = tinhTrangKhiNhan;
        this.giaTriQuyDoi = giaTriQuyDoi;
        this.ghiChu = ghiChu;
        this.taiSanCoc = taiSanCoc;
    }

    public int getMaCTTSC() {
        return maCTTSC;
    }

    public void setMaCTTSC(int maCTTSC) {
        this.maCTTSC = maCTTSC;
    }

    public String getMoTaChiTiet() {
        return moTaChiTiet;
    }

    public void setMoTaChiTiet(String moTaChiTiet) {
        this.moTaChiTiet = moTaChiTiet;
    }

    public String getTinhTrangKhiNhan() {
        return tinhTrangKhiNhan;
    }

    public void setTinhTrangKhiNhan(String tinhTrangKhiNhan) {
        this.tinhTrangKhiNhan = tinhTrangKhiNhan;
    }

    public float getGiaTriQuyDoi() {
        return giaTriQuyDoi;
    }

    public void setGiaTriQuyDoi(float giaTriQuyDoi) {
        this.giaTriQuyDoi = giaTriQuyDoi;
    }

    public String getGhiChu() {
        return ghiChu;
    }

    public void setGhiChu(String ghiChu) {
        this.ghiChu = ghiChu;
    }

    public TaiSanCoc getTaiSanCoc() {
        return taiSanCoc;
    }

    public void setTaiSanCoc(TaiSanCoc taiSanCoc) {
        this.taiSanCoc = taiSanCoc;
    }
}
