package model;

import java.io.Serializable;

public class DanhMucLoi implements Serializable {
    private int maLoi;
    private String tenLoi;
    private String moTaLoi;

    public DanhMucLoi() {
        super();
    }

    public DanhMucLoi(int maLoi, String tenLoi, String moTaLoi) {
        this.maLoi = maLoi;
        this.tenLoi = tenLoi;
        this.moTaLoi = moTaLoi;
    }

    public int getMaLoi() {
        return maLoi;
    }

    public void setMaLoi(int maLoi) {
        this.maLoi = maLoi;
    }

    public String getTenLoi() {
        return tenLoi;
    }

    public void setTenLoi(String tenLoi) {
        this.tenLoi = tenLoi;
    }

    public String getMoTaLoi() {
        return moTaLoi;
    }

    public void setMoTaLoi(String moTaLoi) {
        this.moTaLoi = moTaLoi;
    }

    @Override
    public String toString() {
        return tenLoi;
    }
}
