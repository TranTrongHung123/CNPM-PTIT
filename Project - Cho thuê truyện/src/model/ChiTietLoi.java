package model;

import java.io.Serializable;

public class ChiTietLoi implements Serializable {
    private int maCTL;
    private String viTriLoi;
    private String moTaChiTiet;
    private String ghiChu;
    private DanhMucLoi danhMucLoi;

    public ChiTietLoi() {
        super();
    }

    public ChiTietLoi(int maCTL, String viTriLoi, String moTaChiTiet, String ghiChu, DanhMucLoi danhMucLoi) {
        this.maCTL = maCTL;
        this.viTriLoi = viTriLoi;
        this.moTaChiTiet = moTaChiTiet;
        this.ghiChu = ghiChu;
        this.danhMucLoi = danhMucLoi;
    }

    public int getMaCTL() {
        return maCTL;
    }

    public void setMaCTL(int maCTL) {
        this.maCTL = maCTL;
    }

    public String getViTriLoi() {
        return viTriLoi;
    }

    public void setViTriLoi(String viTriLoi) {
        this.viTriLoi = viTriLoi;
    }

    public String getMoTaChiTiet() {
        return moTaChiTiet;
    }

    public void setMoTaChiTiet(String moTaChiTiet) {
        this.moTaChiTiet = moTaChiTiet;
    }

    public String getGhiChu() {
        return ghiChu;
    }

    public void setGhiChu(String ghiChu) {
        this.ghiChu = ghiChu;
    }

    public DanhMucLoi getDanhMucLoi() {
        return danhMucLoi;
    }

    public void setDanhMucLoi(DanhMucLoi danhMucLoi) {
        this.danhMucLoi = danhMucLoi;
    }
}
