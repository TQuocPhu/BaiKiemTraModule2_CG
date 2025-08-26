package util;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class InputHelper {
    private static final Scanner sc = new Scanner(System.in);

    // Đọc số nguyên an toàn
    public static int readInt(String message) {
        while (true) {
            try {
                System.out.print(message);
                String input = sc.nextLine().trim();
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Lỗi: Vui lòng nhập số nguyên hợp lệ.");
            }
        }
    }

    // Đọc số thực an toàn
    public static double readDouble(String message) {
        while (true) {
            try {
                System.out.print(message);
                String input = sc.nextLine().trim();
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.println("Lỗi: Vui lòng nhập số thực hợp lệ.");
            }
        }
    }

    // Đọc chuỗi (có thể bắt buộc nhập)
    public static String readString(String message, boolean required) {
        while (true) {
            System.out.print(message);
            String input = sc.nextLine().trim();
            if (required && input.isEmpty()) {
                System.out.println("Trường này là bắt buộc, vui lòng nhập lại.");
            } else {
                return input;
            }
        }
    }
    public static LocalDate readDate(String message) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        while (true) {
            try {
                System.out.print(message);
                String input = sc.nextLine().trim();
                return LocalDate.parse(input, formatter);
            } catch (DateTimeParseException e) {
                System.out.println("Lỗi: Ngày không hợp lệ, vui lòng nhập theo định dạng yyyy-MM-dd (ví dụ: 2025-08-26).");
            }
        }
    }
}
