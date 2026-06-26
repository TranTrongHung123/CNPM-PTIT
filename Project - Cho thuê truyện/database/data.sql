USE cho_thue_truyen;

INSERT INTO tblNhanVien (maNV, ten, taiKhoan, matKhau, vaiTro)
VALUES (1, 'A', 'a', 'a@123', 'Nhân viên thu ngân'),
       (2, 'X', 'x', 'x@123', 'Quản lí');

INSERT INTO tblKhachHang (maKH, ten, diaChi, sdt, email, ghiChu)
VALUES (1, 'B', 'Hà Nội', '0912111111', 'b@b.com', NULL),
       (2, 'Bo', 'Sài Gòn', '0912222222', 'bo@bo.com', NULL),
       (3, 'C', 'Đà Nẵng', '0912333333', 'c@c.com', NULL);

INSERT INTO tblDauTruyen (maDauTruyen, tenTruyen, tacGia, nhaXuatBan, namXuatBan, giaThueTheoNgay, tienCoc)
VALUES (1, 'Dế Mèn Phiêu Lưu Ký', 'Tô Hoài', 'Kim Đồng', 2024, 7000, 50000),
       (2, 'Tý Quậy', 'Đào Hải', 'Kim Đồng', 2023, 5000, 30000),
       (3, 'Tấm Cám', 'Dân gian Việt Nam', 'Kim Đồng', 2024, 3000, 25000),
       (4, 'Sọ Dừa', 'Dân gian Việt Nam', 'Kim Đồng', 2016, 8000, 50000);

INSERT INTO tblQuyenTruyen (maVach, tblDauTruyenmaDauTruyen, tapSo, ghiChu)
VALUES (12345, 1, 1, NULL),
       (12346, 2, 1, NULL),
       (12347, 3, 1, NULL),
       (12348, 4, 1, NULL),
       (12349, 2, 2, NULL);

INSERT INTO tblDanhMucLoi (maLoi, tenLoi, moTaLoi)
VALUES (1, 'Rách bìa', 'Rách gáy sách, móp góc bìa, …'),
       (2, 'Dính mực', 'Mực loang, nhòe chữ, ...');

INSERT INTO tblTaiSanCoc (maTaiSan, loaiTaiSan, giaTriQuyDoi)
VALUES (1, 'Tiền mặt', NULL),
       (2, 'CCCD', 100000),
       (3, 'Thẻ sinh viên', 50000);