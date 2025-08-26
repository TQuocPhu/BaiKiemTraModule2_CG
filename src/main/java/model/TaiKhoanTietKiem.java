package model;

import java.time.LocalDate;

public class TaiKhoanTietKiem extends TaiKhoanNganHang {
    private double soTienGui;
    private LocalDate ngayGui;
    private double laiSuat;
    private int kyHan;

    public TaiKhoanTietKiem(int id, String maTaiKhoan, String tenChuTaiKhoan, LocalDate ngayTao,
                            double soTienGui, LocalDate ngayGui, double laiSuat, int kyHan) {
        super(id, maTaiKhoan, tenChuTaiKhoan, ngayTao);
        this.soTienGui = soTienGui;
        this.ngayGui = ngayGui;
        this.laiSuat = laiSuat;
        this.kyHan = kyHan;
    }

    public double getSoTienGui() {
        return soTienGui;
    }

    public void setSoTienGui(double soTienGui) {
        this.soTienGui = soTienGui;
    }

    public LocalDate getNgayGui() {
        return ngayGui;
    }

    public void setNgayGui(LocalDate ngayGui) {
        this.ngayGui = ngayGui;
    }

    public double getLaiSuat() {
        return laiSuat;
    }

    public void setLaiSuat(double laiSuat) {
        this.laiSuat = laiSuat;
    }

    public int getKyHan() {
        return kyHan;
    }

    public void setKyHan(int kyHan) {
        this.kyHan = kyHan;
    }

    @Override
    public String toCSV() {
        return String.format("%d,%s,%s,%s,%.2f,%s,%.2f,%d",
                getId(), getMaTaiKhoan(), getTenChuTaiKhoan(), getNgayTao(),
                soTienGui, ngayGui, laiSuat, kyHan);
    }

    @Override
    public String toString() {
        return super.toString() +
                String.format(" | Số tiền gửi: %.2f | Ngày gửi: %s | Lãi suất: %.2f | Kỳ hạn: %d tháng",
                        soTienGui, ngayGui, laiSuat, kyHan);
    }
}
