package model;

import java.time.LocalDate;

public class TaiKhoanThanhToan extends TaiKhoanNganHang {
    private String soThe;
    private double soDu;

    public TaiKhoanThanhToan(int id, String maTaiKhoan, String tenChuTaiKhoan, LocalDate ngayTao,
                             String soThe, double soDu) {
        super(id, maTaiKhoan, tenChuTaiKhoan, ngayTao);
        this.soThe = soThe;
        this.soDu = soDu;
    }

    public String getSoThe() {
        return soThe;
    }

    public void setSoThe(String soThe) {
        this.soThe = soThe;
    }

    public double getSoDu() {
        return soDu;
    }

    public void setSoDu(double soDu) {
        this.soDu = soDu;
    }

    @Override
    public String toCSV() {
        return String.format("%d,%s,%s,%s,%s,%.2f",
                getId(), getMaTaiKhoan(), getTenChuTaiKhoan(), getNgayTao(),
                soThe, soDu);
    }

    @Override
    public String toString() {
        return super.toString() +
                String.format(" | Số thẻ: %s | Số dư: %.2f", soThe, soDu);
    }
}
