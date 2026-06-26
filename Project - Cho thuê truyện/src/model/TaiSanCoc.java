package model;

import java.io.Serializable;

public class TaiSanCoc implements Serializable {
    private int maTaiSan;
    private String loaiTaiSan;
    private float giaTriQuyDoi;

    public TaiSanCoc() {
        super();
    }

    public TaiSanCoc(String loaiTaiSan, float giaTriQuyDoi) {
        this.loaiTaiSan = loaiTaiSan;
        this.giaTriQuyDoi = giaTriQuyDoi;
    }

    public int getMaTaiSan() {
        return maTaiSan;
    }

    public void setMaTaiSan(int maTaiSan) {
        this.maTaiSan = maTaiSan;
    }

    public String getLoaiTaiSan() {
        return loaiTaiSan;
    }

    public void setLoaiTaiSan(String loaiTaiSan) {
        this.loaiTaiSan = loaiTaiSan;
    }

    public float getGiaTriQuyDoi() {
        return giaTriQuyDoi;
    }

    public void setGiaTriQuyDoi(float giaTriQuyDoi) {
        this.giaTriQuyDoi = giaTriQuyDoi;
    }

    @Override
    public String toString() {
        return loaiTaiSan;
    }
}
