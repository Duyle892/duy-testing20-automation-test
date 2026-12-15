import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
//        vòng lặp
//        for (khuyên dùng cho automation test), while, do...while
//        B1: điều kiện bắt đầu vòng lặp
//        B2: tìm điều kiện kết thúc vòng lặp (quan trọng)
//        B3: bước nhảy để tiến tới điều kiện dừng (quan trọng)
//        for(<điều kiện bắt đầu vòng lặp>; <điều kiện dừng>; <bước nhảy>) {
//              code ở đây
//        }
//        Bài 1: in các số từ 1 -> 50
//        có biến chạy (i) để chạy xuyên suốt vòng lặp
//        B1: điều kiện bắt đầu vòng lặp: i = 1
//        B2: điều kiện dừng: i <= 50
//        B3: bước nhảy: i = i + 1 => i++
//        for (int i = 1; i <= 50; i++) {}
//        => Tạo function cho bài 1
        inSo1Den50();

//        Bài 2: tính tổng các số từ 1 đến 50
//        B1: i = 1
//        B2: i <= 50
//        B3: i++
//        biến sum để cộng dồn các số từ 1 -> 50
        tong1Den50();

//        Bài 3: tính tổng các số chẵn từ 1 -> 100
        tongSoChantu1Den100();

//        Bài 4: in bảng cửu chương bất kỳ (n: 2 -> 9)
        inBangCuuChuong(7);
//        mảng - array
        int[] arr = {4, 1, 5, 8, 9, 10};
//        Bài 1: in các số trong arr
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }

        System.out.println("--------------------------------");

//        Bài 2: in các số chẵn trong arr
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 0) {
                System.out.println(arr[i]);
            }
        }

        System.out.println("--------------------------------");

//        Bài 3: tìm số lớn nhất trong arr
//        lấy phần tử đầu tiên làm số "lớn nhất"
        int max = arr[0];
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        System.out.println("Số lớn nhất trong arr: " + max);

        System.out.println("--------------------------------");
//         Bài 4: đảo ngược mảng
//        4, 1, 5, 8, 9, 10
//        10, 9, 8, 5, 1, 4
//        B1: i = arr.length - 1 (index cuối của arr)
//        B2: i >= 0
//        B3: i--
        for (int i = arr.length - 1; i >= 0; i--) {
            System.out.println(arr[i]);
        }

        System.out.println("--------------------------------");

//        Bài 5: sắp xếp arr theo thứ tự tăng dần
//        dùng thư viện java để hỗ trợ sắp xếp
//        => Arrays có sẵn của Java
//        => sort()
//        Lưu ý: hàm sort sẽ thay đổi vị trí các phần tử của mảng
//        Khuyên: sao chép ra mảng mới rồi sử dụng nó => copyOf
//        sao chép bao nhiêu phần tử của mảng cũ
        int[] copyArr = Arrays.copyOf(arr, arr.length);
        Arrays.sort(copyArr);
//        in các phần tử của copyArr => toString()
        System.out.println(Arrays.toString(copyArr));

//        load dữ liệu lên từ file csv, excel và lưu vào java
//        hiểu cách lưu trữ đối tượng vào java => object, JSON
//        đối tượng users: taiKhoan, matKhau, expected
//        {"admin", "123456", "success"},
//        {"user", "123456", "fail"}
//        => Lưu theo dạng ma trận (matrix) => M (số hàng)xN (số cột)
//        String[][]
        String[][] duLieu = {
                {"admin", "123456", "success"},
                {"user", "123456", "fail"}
        };
//        dùng 2 vòng for lồng nhau
//        vòng for 1 => số hàng
//        vòng for 2 => số cột
        for (int hang = 0; hang < duLieu.length; hang++) {
            for (int cot = 0; cot < duLieu[hang].length; cot++) {
                System.out.println(duLieu[hang][cot]);
            }
        }

//        ánh xạ automation test -> selenium
//        TestNG
//        load dữ liệu => Object[][] của TestNG
    }

    public static void inSo1Den50() {
        System.out.println("In các số từ 1 đến 50:");
        for (int i = 1; i <= 50; i++) {
            System.out.println(i);
        }
    }

    public static void tong1Den50() {
        int sum = 0;
        for (int i = 1; i <= 50; i++) {
            sum = sum + i; // sum+= i
        }
        System.out.println("Tổng các số từ 1 đến 55: " + sum);
    }

    public static void tongSoChantu1Den100() {
        int sum2 = 0;
        for (int i = 2; i <= 100; i+= 2) {
            sum2 = sum2 + i; // sum2+= i
        }
        System.out.println("Tổng các số chẵn từ 1 đến 100: " + sum2);
    }

    public static void inBangCuuChuong(int n) {
        if (n < 2 || n > 9) {
            System.out.println("Nhập vào số từ 2 đến 9");
            return; // dừng ngay tại đây vì n không nằm trong 2 -> 9
        }
        for (int i = 1; i <= 10; i++) {
//            cách 1: nối chuỗi
//            System.out.println(n + " x " + i + " = " + (n * i));
//            cách 2: dùng String.format()
//            %d => số nguyên
//            %s => chuỗi
//            %f => số thực
//            %b => boolean
//            %n => xuống dòng
//            %c => ký tự (char)
//            flag thường gặp
//            - => căn trái => String.format("%-5d|", 42) => "42     |"
//            0 => đếm số 0 => String.format("%05d", 42) => "00042"
            String format = String.format("%d x %d = %d", n, i, n * i);
            System.out.println(format);
        }
    }

}