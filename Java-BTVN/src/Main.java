//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
//        Bài 1: Tính tổng các số chẵn
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập số nguyên dương n: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Vui lòng nhập số nguyên dương.");
        } else {
            System.out.println("Tổng các số chẵn: " + tinhTongSoChan(n));
        }

        System.out.println("======================");

//        Bài 2: In chữ cái đầu của mỗi từ
        System.out.println(layChuCaiDau("Xin chào các bạn"));
        System.out.println(layChuCaiDau("Hello World"));

        System.out.println("======================");

//        Bài 3: Tính thuế thu nhập cá nhân dựa trên mức thu nhập hàng năm của một người
        // Yêu cầu 1: Nhập thu nhập hàng năm
        System.out.print("Nhập thu nhập hàng năm (đồng): ");
        double thuNhap = sc.nextDouble();

        if (thuNhap < 0) {
            System.out.println("Thu nhập không hợp lệ.");
        } else {
            // Yêu cầu 2: Tính thuế
            double thue = tinhThue(thuNhap);

            // Yêu cầu 3: Xuất số thuế phải trả
            System.out.printf("Số thuế phải trả: %,.0f đồng%n", thue);
        }
        sc.close();
    }

//        Bài 1: Tính tổng các số chẵn
    public static int tinhTongSoChan(int n) {
        int tong = 0;
        for (int i = 2; i <= n; i += 2) {
            tong += i;
        }
        return tong;
    }

//        Bài 2: In chữ cái đầu của mỗi từ
    public static String layChuCaiDau(String chuoi) {
        String ketQua = "";
        for (String tu : chuoi.trim().split("\\s+")) {
            if (!tu.isEmpty()) {
                ketQua += Character.toUpperCase(tu.charAt(0)) + " ";
            }
        }
        return ketQua.trim();
    }
//        Bài 3: Tính thuế thu nhập cá nhân dựa trên mức thu nhập hàng năm của một người
    public static double tinhThue(double thuNhap) {
        double[] mucTren = {5e6, 10e6, 18e6, 32e6, 52e6, 80e6, Double.MAX_VALUE};
        double[] thueSuat = {0.05, 0.10, 0.15, 0.20, 0.25, 0.30, 0.35};

        double thue = 0;
        double mucDuoi = 0;

        for (int i = 0; i < mucTren.length && thuNhap > mucDuoi; i++) {
            thue += (Math.min(thuNhap, mucTren[i]) - mucDuoi) * thueSuat[i];
            mucDuoi = mucTren[i];
        }
        return thue;
    }
}