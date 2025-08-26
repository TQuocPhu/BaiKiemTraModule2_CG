package model;

import java.time.LocalDate;

public abstract class TaiKhoanNganHang {
    private int id;
    private String maTaiKhoan;
    private String tenChuTaiKhoan;
    private LocalDate ngayTao;

    public TaiKhoanNganHang(int id, String maTaiKhoan, String tenChuTaiKhoan, LocalDate ngayTao) {
        this.id = id;
        this.maTaiKhoan = maTaiKhoan;
        this.tenChuTaiKhoan = tenChuTaiKhoan;
        this.ngayTao = ngayTao;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMaTaiKhoan() {
        return maTaiKhoan;
    }

    public void setMaTaiKhoan(String maTaiKhoan) {
        this.maTaiKhoan = maTaiKhoan;
    }

    public String getTenChuTaiKhoan() {
        return tenChuTaiKhoan;
    }

    public void setTenChuTaiKhoan(String tenChuTaiKhoan) {
        this.tenChuTaiKhoan = tenChuTaiKhoan;
    }

    public LocalDate getNgayTao() {
        return ngayTao;
    }

    public void setNgayTao(LocalDate ngayTao) {
        this.ngayTao = ngayTao;
    }

    public abstract String toCSV();

    @Override
    public String toString() {
        return String.format("ID: %d | Mã TK: %s | Chủ TK: %s | Ngày tạo: %s",
                id, maTaiKhoan, tenChuTaiKhoan, ngayTao);
    }
}
