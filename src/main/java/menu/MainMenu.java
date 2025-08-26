package menu;

import model.*;
import service.BankAccountManager;
import exp.NotFoundBankAccountException;
import util.InputHelper;

import java.time.LocalDate;
import java.util.List;

public class MainMenu {
    private final BankAccountManager manager = new BankAccountManager();

    // ======= Main Menu =======
    public void showMainMenu() {
        while (true) {
            System.out.println("\n===== MENU QUẢN LÝ TÀI KHOẢN NGÂN HÀNG =====");
            System.out.println("Chọn chức năng theo số để tiếp tục: ");
            System.out.println("1. Thêm mới");
            System.out.println("2. Xóa");
            System.out.println("3. Xem danh sách");
            System.out.println("4. Tìm kiếm");
            System.out.println("5. Thoát");

            int choice = InputHelper.readInt("Chọn chức năng (1-5): ");

            switch (choice) {
                case 1 -> themMoi();
                case 2 -> xoaTaiKhoan();
                case 3 -> xemDanhSach();
                case 4 -> timKiem();
                case 5 -> {
                    System.out.println("Thoát chương trình.");
                    return;
                }
                default -> System.out.println("Lựa chọn không hợp lệ! Vui lòng nhập số từ 1-5.");
            }
        }
    }

    // ======= Thêm mới =======
    private void themMoi() {
        int loai = InputHelper.readInt("Nhập loại tài khoản (1. Tiết kiệm, 2. Thanh toán): ");

        if (loai != 1 && loai != 2) {
            System.out.println("Loại tài khoản không hợp lệ! Chỉ chọn 1 (Tiết kiệm) hoặc 2 (Thanh toán).");
            return;
        }

        String maTk = InputHelper.readString("Mã tài khoản: ", true);
        if (manager.existsByMaTk(maTk)) {
            System.out.println("        Mã tài khoản đã tồn tại. Vui lòng nhập mã khác!");
            return;
        }

        String tenChu = InputHelper.readString("Tên chủ tài khoản: ", true);
        LocalDate ngayTao = LocalDate.now();

        try {
            if (loai == 1) {
                double soTienGui = InputHelper.readDouble("Số tiền gửi tiết kiệm: ");
                if (soTienGui <= 0) {
                    System.out.println("Số tiền phải lớn hơn 0.");
                    return;
                }

                LocalDate ngayGui = InputHelper.readDate("Ngày gửi (yyyy-mm-dd): ");
                double laiSuat = InputHelper.readDouble("Lãi suất (%): ");
                int kyHan = InputHelper.readInt("Kỳ hạn (tháng): ");

                TaiKhoanTietKiem tk = new TaiKhoanTietKiem(0, maTk, tenChu, ngayTao,
                        soTienGui, ngayGui, laiSuat, kyHan);
                manager.addAccount(tk);

            } else if (loai == 2) {
                String soThe = InputHelper.readString("Số thẻ: ", true);
                if (manager.existsBySoThe(soThe)) {
                    System.out.println("Số thẻ đã tồn tại. Vui lòng nhập số khác!");
                    return;
                }

                double soDu = InputHelper.readDouble("Số dư: ");
                if (soDu < 0) {
                    System.out.println("Số dư không được âm.");
                    return;
                }

                TaiKhoanThanhToan tk = new TaiKhoanThanhToan(0, maTk, tenChu, ngayTao,
                        soThe, soDu);
                manager.addAccount(tk);
            }

            System.out.println("Thêm mới thành công!");

        } catch (Exception e) {
            System.out.println("Lỗi khi thêm mới: " + e.getMessage());
        }
    }


    // ======= Xóa =======
    private void xoaTaiKhoan() {
        String maTk = InputHelper.readString("Nhập mã tài khoản cần xóa: ", true);

        try {
            List<TaiKhoanNganHang> list = manager.getAllAccounts();
            boolean found = false;
            for (TaiKhoanNganHang acc : list) {
                if (acc.getMaTaiKhoan().equalsIgnoreCase(maTk)) {
                    found = true;
                    String confirm = InputHelper.readString("Bạn có chắc chắn muốn xóa? (Yes/No): ", true);
                    if ("Yes".equalsIgnoreCase(confirm)) {
                        manager.removeAccount(maTk);
                        System.out.println("Đã xóa tài khoản.");
                    } else {
                        System.out.println("Hủy thao tác xóa.");
                    }
                    break;
                }
            }
            if (!found) {
                throw new NotFoundBankAccountException("Tài khoản không tồn tại.");
            }
        } catch (NotFoundBankAccountException e) {
            System.out.println(e.getMessage());
        }
    }

    // ======= Xem danh sách =======
    private void xemDanhSach() {
        List<TaiKhoanNganHang> list = manager.getAllAccounts();
        if (list.isEmpty()) {
            System.out.println("Chưa có tài khoản nào.");
        } else {
            for (TaiKhoanNganHang acc : list) {
                System.out.println(acc);
            }
        }
    }

    // ======= Tìm kiếm =======
    private void timKiem() {
        String keyword = InputHelper.readString("Nhập từ khóa cần tìm: ", true);

        List<TaiKhoanNganHang> result = manager.search(keyword);
        if (result.isEmpty()) {
            System.out.println("Không tìm thấy tài khoản nào.");
        } else {
            System.out.println("Kết quả tìm kiếm:");
            for (TaiKhoanNganHang acc : result) {
                System.out.println(acc);
            }
        }
    }
}
