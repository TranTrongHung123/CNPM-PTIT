CREATE DATABASE cho_thue_truyen
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE cho_thue_truyen;

CREATE TABLE tblNhanVien
(
    maNV     INT PRIMARY KEY AUTO_INCREMENT,
    ten      VARCHAR(50) NOT NULL,
    taiKhoan VARCHAR(25) NOT NULL,
    matKhau  VARCHAR(25) NOT NULL,
    vaiTro   VARCHAR(50) NOT NULL
);

CREATE TABLE tblKhachHang
(
    maKH   INT PRIMARY KEY AUTO_INCREMENT,
    ten    VARCHAR(50)  NOT NULL,
    diaChi VARCHAR(50)  NOT NULL,
    sdt    VARCHAR(25)  NOT NULL,
    email  VARCHAR(50)  NULL,
    ghiChu VARCHAR(255) NULL
);

CREATE TABLE tblDauTruyen
(
    maDauTruyen     INT PRIMARY KEY AUTO_INCREMENT,
    tenTruyen       VARCHAR(50) NOT NULL,
    tacGia          VARCHAR(50) NOT NULL,
    nhaXuatBan      VARCHAR(50) NOT NULL,
    namXuatBan      INT         NOT NULL,
    giaThueTheoNgay FLOAT       NOT NULL,
    tienCoc         FLOAT       NOT NULL
);

CREATE TABLE tblTaiSanCoc
(
    maTaiSan     INT PRIMARY KEY AUTO_INCREMENT,
    loaiTaiSan   VARCHAR(50) NOT NULL,
    giaTriQuyDoi FLOAT       NULL
);

CREATE TABLE tblDanhMucLoi
(
    maLoi   INT PRIMARY KEY AUTO_INCREMENT,
    tenLoi  VARCHAR(50)  NOT NULL,
    moTaLoi VARCHAR(255) NOT NULL
);

CREATE TABLE tblQuyenTruyen
(
    maVach                  INT PRIMARY KEY,
    tapSo                   INT          NOT NULL,
    ghiChu                  VARCHAR(255) NULL,
    tblDauTruyenmaDauTruyen INT          NOT NULL,
    FOREIGN KEY (tblDauTruyenmaDauTruyen) REFERENCES tblDauTruyen (maDauTruyen)
);

CREATE TABLE tblPhieuMuon
(
    maPhieuMuon      INT PRIMARY KEY AUTO_INCREMENT,
    ngayMuon         DATE         NOT NULL,
    ghiChu           VARCHAR(255) NULL,
    tblNhanVienmaNV  INT          NOT NULL,
    tblKhachHangmaKH INT          NOT NULL,
    FOREIGN KEY (tblNhanVienmaNV) REFERENCES tblNhanVien (maNV),
    FOREIGN KEY (tblKhachHangmaKH) REFERENCES tblKhachHang (maKH)
);

CREATE TABLE tblChiTietPhieuMuon
(
    maCTPM                  INT PRIMARY KEY AUTO_INCREMENT,
    giaThueLucMuon          FLOAT        NOT NULL,
    hanTra                  DATE         NOT NULL,
    ghiChu                  VARCHAR(255) NULL,
    tblPhieuMuonmaPhieuMuon INT          NOT NULL,
    tblQuyenTruyenmaVach    INT          NOT NULL,
    FOREIGN KEY (tblPhieuMuonmaPhieuMuon) REFERENCES tblPhieuMuon (maPhieuMuon),
    FOREIGN KEY (tblQuyenTruyenmaVach) REFERENCES tblQuyenTruyen (maVach)
);

CREATE TABLE tblChiTietTaiSanCoc
(
    maCTTSC                 INT PRIMARY KEY AUTO_INCREMENT,
    moTaChiTiet             VARCHAR(255) NOT NULL,
    tinhTrangLucNhan        VARCHAR(255) NOT NULL,
    giaTriQuyDoi            FLOAT        NOT NULL,
    ghiChu                  VARCHAR(255) NULL,
    tblPhieuMuonmaPhieuMuon INT          NOT NULL,
    tblTaiSanCocmaTaiSan    INT          NOT NULL,
    FOREIGN KEY (tblPhieuMuonmaPhieuMuon) REFERENCES tblPhieuMuon (maPhieuMuon),
    FOREIGN KEY (tblTaiSanCocmaTaiSan) REFERENCES tblTaiSanCoc (maTaiSan)
);

CREATE TABLE tblChiTietLoi
(
    maCTL                     INT PRIMARY KEY AUTO_INCREMENT,
    viTriLoi                  VARCHAR(50)  NOT NULL,
    moTaChiTiet               VARCHAR(255) NOT NULL,
    ghiChu                    VARCHAR(255) NULL,
    tblChiTietPhieuMuonmaCTPM INT          NOT NULL,
    tblDanhMucLoimaLoi        INT          NOT NULL,
    FOREIGN KEY (tblChiTietPhieuMuonmaCTPM) REFERENCES tblChiTietPhieuMuon (maCTPM),
    FOREIGN KEY (tblDanhMucLoimaLoi) REFERENCES tblDanhMucLoi (maLoi)
);