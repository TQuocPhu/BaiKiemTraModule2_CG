package service;
import model.*;

import java.io.*;
import java.nio.file.*;
import java.time.LocalDate;
import java.util.*;

public class BankAccountManager {
    private static final String FILE_PATH = "data/bank_accounts.csv";
    private List<TaiKhoanNganHang> accounts;

    public BankAccountManager() {
        accounts = new ArrayList<>();
        loadFromFile();
    }

    private void loadFromFile() {
        accounts.clear();
        try {
            List<String> lines = Files.readAllLines(Paths.get(FILE_PATH));
            for (String line : lines) {
                if (line.trim().isEmpty()) continue; // bỏ dòng trống
                String[] parts = line.split(",");

                // TaiKhoanTietKiem (8 cột)
                if (parts.length == 8) {
                    int id = Integer.parseInt(parts[0]);
                    String maTk = parts[1];
                    String tenChu = parts[2];
                    LocalDate ngayTao = LocalDate.parse(parts[3]);
                    double soTienGui = Double.parseDouble(parts[4]);
                    LocalDate ngayGui = LocalDate.parse(parts[5]);
                    double laiSuat = Double.parseDouble(parts[6]);
                    int kyHan = Integer.parseInt(parts[7]);

                    accounts.add(new TaiKhoanTietKiem(id, maTk, tenChu, ngayTao,
                            soTienGui, ngayGui, laiSuat, kyHan));
                }
                // TaiKhoanThanhToan (6 cột)
                else if (parts.length == 6) {
                    int id = Integer.parseInt(parts[0]);
                    String maTk = parts[1];
                    String tenChu = parts[2];
                    LocalDate ngayTao = LocalDate.parse(parts[3]);
                    String soThe = parts[4];
                    double soDu = Double.parseDouble(parts[5]);

                    accounts.add(new TaiKhoanThanhToan(id, maTk, tenChu, ngayTao,
                            soThe, soDu));
                }
            }
        } catch (IOException e) {
            System.out.println("Chưa có file dữ liệu, sẽ tạo mới khi thêm.");
        }
    }

    private void saveToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH))) {
            for (TaiKhoanNganHang acc : accounts) {
                writer.write(acc.toCSV());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Lỗi ghi file: " + e.getMessage());
        }
    }

    private int generateId() {
        if (accounts.isEmpty()) return 1;
        return accounts.get(accounts.size() - 1).getId() + 1;
    }

    public boolean existsByMaTk(String maTk) {
        for (TaiKhoanNganHang acc : accounts) {
            if (acc.getMaTaiKhoan().equalsIgnoreCase(maTk)) {
                return true;
            }
        }
        return false;
    }

    public boolean existsBySoThe(String soThe) {
        for (TaiKhoanNganHang acc : accounts) {
            if (acc instanceof TaiKhoanThanhToan) {
                TaiKhoanThanhToan ttt = (TaiKhoanThanhToan) acc;
                if (ttt.getSoThe().equalsIgnoreCase(soThe)) {
                    return true;
                }
            }
        }
        return false;
    }


    public void addAccount(TaiKhoanNganHang account) {
        account.setId(generateId());
        accounts.add(account);
        saveToFile();
    }

    public boolean removeAccount(String maTaiKhoan) {
        for (TaiKhoanNganHang acc : accounts) {
            if (acc.getMaTaiKhoan().equalsIgnoreCase(maTaiKhoan)) {
                accounts.remove(acc);
                saveToFile();
                return true;
            }
        }
        return false;
    }

    public List<TaiKhoanNganHang> search(String keyword) {
        List<TaiKhoanNganHang> result = new ArrayList<>();
        for (TaiKhoanNganHang acc : accounts) {
            if (acc.getMaTaiKhoan().toLowerCase().contains(keyword.toLowerCase())
                    || acc.getTenChuTaiKhoan().toLowerCase().contains(keyword.toLowerCase())) {
                result.add(acc);
            }
        }
        return result;
    }

    public List<TaiKhoanNganHang> getAllAccounts() {
        return accounts;
    }
}
