package model;

import java.io.Serializable;

public class QuyenTruyen implements Serializable {
    private int maVach;
    private int tapSo;
    private String ghiChu;
    private DauTruyen dauTruyen;

    public QuyenTruyen() {
        super();
    }

    public QuyenTruyen(int maVach, int tapSo, String ghiChu, DauTruyen dauTruyen) {
        this.maVach = maVach;
        this.tapSo = tapSo;
        this.ghiChu = ghiChu;
        this.dauTruyen = dauTruyen;
    }

    public int getMaVach() {
        return maVach;
    }

    public void setMaVach(int maVach) {
        this.maVach = maVach;
    }

    public int getTapSo() {
        return tapSo;
    }

    public void setTapSo(int tapSo) {
        this.tapSo = tapSo;
    }

    public String getGhiChu() {
        return ghiChu;
    }

    public void setGhiChu(String ghiChu) {
        this.ghiChu = ghiChu;
    }

    public DauTruyen getDauTruyen() {
        return dauTruyen;
    }

    public void setDauTruyen(DauTruyen dauTruyen) {
        this.dauTruyen = dauTruyen;
    }
}
