package model;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;

public class ChiTietPhieuMuon implements Serializable {
    private int maCTPM;
    private float giaThueLucMuon;
    private LocalDate hanTra;
    private String ghiChu;
    private QuyenTruyen quyenTruyen;
    private ArrayList<ChiTietLoi> dsChiTietLoi = new ArrayList<>();

    public ChiTietPhieuMuon() {
        super();
    }

    public ChiTietPhieuMuon(int maCTPM, float giaThueLucMuon, LocalDate hanTra, String ghiChu, QuyenTruyen quyenTruyen, ArrayList<ChiTietLoi> dsChiTietLoi) {
        this.maCTPM = maCTPM;
        this.giaThueLucMuon = giaThueLucMuon;
        this.hanTra = hanTra;
        this.ghiChu = ghiChu;
        this.quyenTruyen = quyenTruyen;
        this.dsChiTietLoi = dsChiTietLoi;
    }

    public int getMaCTPM() {
        return maCTPM;
    }

    public void setMaCTPM(int maCTPM) {
        this.maCTPM = maCTPM;
    }

    public float getGiaThueLucMuon() {
        return giaThueLucMuon;
    }

    public void setGiaThueLucMuon(float giaThueLucMuon) {
        this.giaThueLucMuon = giaThueLucMuon;
    }

    public LocalDate getHanTra() {
        return hanTra;
    }

    public void setHanTra(LocalDate hanTra) {
        this.hanTra = hanTra;
    }

    public String getGhiChu() {
        return ghiChu;
    }

    public void setGhiChu(String ghiChu) {
        this.ghiChu = ghiChu;
    }

    public QuyenTruyen getQuyenTruyen() {
        return quyenTruyen;
    }

    public void setQuyenTruyen(QuyenTruyen quyenTruyen) {
        this.quyenTruyen = quyenTruyen;
    }

    public ArrayList<ChiTietLoi> getDsChiTietLoi() {
        return dsChiTietLoi;
    }

    public void setDsChiTietLoi(ArrayList<ChiTietLoi> dsChiTietLoi) {
        this.dsChiTietLoi = dsChiTietLoi;
    }
}
