package model;

import java.io.Serializable;
import java.util.ArrayList;

public class DauTruyen implements Serializable {
    private int maDauTruyen;
    private String tenTruyen;
    private String tacGia;
    private String nhaXuatBan;
    private int namXuatBan;
    private float giaThueTheoNgay;
    private float tienCoc;
    private ArrayList<QuyenTruyen> dsQuyenTruyen = new ArrayList<>();

    public DauTruyen() {
        super();
    }

    public DauTruyen(int maDauTruyen, String tenTruyen, String tacGia, String nhaXuatBan, int namXuatBan, float giaThueTheoNgay, float tienCoc, ArrayList<QuyenTruyen> dsQuyenTruyen) {
        this.maDauTruyen = maDauTruyen;
        this.tenTruyen = tenTruyen;
        this.tacGia = tacGia;
        this.nhaXuatBan = nhaXuatBan;
        this.namXuatBan = namXuatBan;
        this.giaThueTheoNgay = giaThueTheoNgay;
        this.tienCoc = tienCoc;
        this.dsQuyenTruyen = dsQuyenTruyen;
    }

    public int getMaDauTruyen() {
        return maDauTruyen;
    }

    public void setMaDauTruyen(int maDauTruyen) {
        this.maDauTruyen = maDauTruyen;
    }

    public String getTenTruyen() {
        return tenTruyen;
    }

    public void setTenTruyen(String tenTruyen) {
        this.tenTruyen = tenTruyen;
    }

    public String getTacGia() {
        return tacGia;
    }

    public void setTacGia(String tacGia) {
        this.tacGia = tacGia;
    }

    public String getNhaXuatBan() {
        return nhaXuatBan;
    }

    public void setNhaXuatBan(String nhaXuatBan) {
        this.nhaXuatBan = nhaXuatBan;
    }

    public int getNamXuatBan() {
        return namXuatBan;
    }

    public void setNamXuatBan(int namXuatBan) {
        this.namXuatBan = namXuatBan;
    }

    public float getGiaThueTheoNgay() {
        return giaThueTheoNgay;
    }

    public void setGiaThueTheoNgay(float giaThueTheoNgay) {
        this.giaThueTheoNgay = giaThueTheoNgay;
    }

    public float getTienCoc() {
        return tienCoc;
    }

    public void setTienCoc(float tienCoc) {
        this.tienCoc = tienCoc;
    }

    public ArrayList<QuyenTruyen> getDsQuyenTruyen() {
        return dsQuyenTruyen;
    }

    public void setDsQuyenTruyen(ArrayList<QuyenTruyen> dsQuyenTruyen) {
        this.dsQuyenTruyen = dsQuyenTruyen;
    }
}
