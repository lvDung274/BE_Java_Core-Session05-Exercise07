package vn.edu.rikkei.session05.ex07;

import java.util.Scanner;
import java.util.regex.Pattern;

public class RecruitmentCandidateProfileVetting {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        final String REGEX_ID = "^HR-\\d{4}$";
        final String REGEX_CCCD = "^\\d{12}$";
        final String REGEX_EMAIL = "^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,6}$";

        String[] approvedCandidates = new String[100];
        int totalEvaluatedCount = 0;
        int approvedCount = 0;

        int choice;
        do {
            System.out.println("\n=========================================================");
            System.out.println("  HỆ THỐNG THẨM ĐỊNH HỒ SƠ TUYỂN DỤNG - RIKKEI HR");
            System.out.println("=========================================================");
            System.out.println("1. Thẩm định hồ sơ mới   | 2. Danh sách Đạt chuẩn");
            System.out.println("3. Thống kê tỷ lệ        | 4. Thoát");
            System.out.print("Chọn chức năng (1-4): ");

            while (!sc.hasNextInt()) {
                System.out.print("Vui lòng nhập số hợp lệ từ 1 đến 4: ");
                sc.next();
            }
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.println("\n--- THẨM ĐỊNH HỒ SƠ ỨNG VIÊN MỚI ---");
                    System.out.print("Nhập Mã ứng viên (HR-xxxx): ");
                    String candidateId = sc.nextLine().trim();

                    System.out.print("Nhập Họ tên: ");
                    String rawName = sc.nextLine();

                    System.out.print("Nhập CCCD (12 số): ");
                    String cccd = sc.nextLine().trim();

                    System.out.print("Nhập Email: ");
                    String email = sc.nextLine().trim();

                    totalEvaluatedCount++;

                    boolean isIdValid = Pattern.matches(REGEX_ID, candidateId);
                    boolean isCccdValid = Pattern.matches(REGEX_CCCD, cccd);
                    boolean isEmailValid = Pattern.matches(REGEX_EMAIL, email);

                    if (!isIdValid || !isCccdValid || !isEmailValid) {
                        System.out.println("\n[LỖI THẨM ĐỊNH]: Hồ sơ bị từ chối do sai định dạng các trường sau:");
                        if (!isIdValid) System.out.println(" - Mã ứng viên không hợp lệ (Phải đúng định dạng HR-xxxx).");
                        if (!isCccdValid) System.out.println(" - Số CCCD không hợp lệ (Phải có đúng 12 chữ số).");
                        if (!isEmailValid) System.out.println(" - Địa chỉ Email không hợp lệ.");
                        break;
                    }


                    String trimmedName = rawName.trim().replaceAll("\\s+", " ");
                    String[] words = trimmedName.split(" ");
                    StringBuilder sbName = new StringBuilder();

                    for (int i = 0; i < words.length; i++) {
                        if (!words[i].isEmpty()) {
                            String capitalizedWord = words[i].substring(0, 1).toUpperCase()
                                    + words[i].substring(1).toLowerCase();
                            sbName.append(capitalizedWord);
                            if (i < words.length - 1) {
                                sbName.append(" ");
                            }
                        }
                    }
                    String normalizedFullName = sbName.toString();

                    String candidateRecord = "Mã: " + candidateId + " | Tên: " + normalizedFullName + " | CCCD: " + cccd + " | Email: " + email;
                    approvedCandidates[approvedCount] = candidateRecord;
                    approvedCount++;


                    System.out.println("\n+=======================================================+");
                    System.out.println("|           PHIẾU THẨM ĐỊNH HỒ SƠ ỨNG VIÊN              |");
                    System.out.println("+=======================================================+");
                    System.out.printf("| Mã ứng viên:       %-30s |\n", candidateId + " (Hợp lệ)");
                    System.out.printf("| Họ tên chuẩn hóa:  %-30s |\n", normalizedFullName);
                    System.out.printf("| CCCD:              %-30s |\n", cccd + " (Hợp lệ)");
                    System.out.printf("| Email:             %-30s |\n", email + " (Hợp lệ)");
                    System.out.println("|-------------------------------------------------------|");
                    System.out.printf("| KẾT QUẢ THẨM ĐỊNH: %-30s |\n", "HỒ SƠ ĐẠT CHUẨN — ĐÃ PHÊ DUYỆT");
                    System.out.println("+=======================================================+");
                    break;

                case 2:
                    System.out.println("\n--- DANH SÁCH HỒ SƠ ĐẠT CHUẨN ĐÃ DUYỆT ---");
                    if (approvedCount == 0) {
                        System.out.println("Chưa có hồ sơ nào đạt chuẩn được ghi nhận.");
                    } else {
                        for (int i = 0; i < approvedCount; i++) {
                            System.out.println((i + 1) + ". " + approvedCandidates[i]);
                        }
                    }
                    break;

                case 3:
                    System.out.println("\n--- THỐNG KÊ TỶ LỆ HỒ SƠ HỢP LỆ ---");
                    if (totalEvaluatedCount == 0) {
                        System.out.println("Chưa có dữ liệu thẩm định nào được thực hiện.");
                    } else {
                        double percentage = (double) approvedCount / totalEvaluatedCount * 100;
                        System.out.println("Tổng số hồ sơ đã kiểm tra: " + totalEvaluatedCount);
                        System.out.println("Tổng số hồ sơ đạt chuẩn:   " + approvedCount);
                        System.out.printf("Tỷ lệ hồ sơ hợp lệ:       %.2f%%\n", percentage);
                    }
                    break;

                case 4:
                    System.out.println("\nCảm ơn bạn đã sử dụng hệ thống Rikkei HR. Tạm biệt!");
                    break;

                default:
                    System.out.println("\n[CẢNH BÁO]: Lựa chọn không hợp lệ. Vui lòng chọn từ 1 đến 4.");
            }
        } while (choice != 4);

        sc.close();
    }
}
