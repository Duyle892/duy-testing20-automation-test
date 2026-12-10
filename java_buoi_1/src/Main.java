import java.util.Scanner;

// tên class trùng với tên file
public class Main {
//    tên main không được sửa
//    vì đây là nơi java sẽ chạy code
    public static void main(String[] args) {
//        đây là comment code
//        java sẽ không đi qua những comment này
//        Ctrl + ? - windows
//        làm quen với in dữ liệu ra màn hình terminal
        System.out.println("Hello World");
        System.out.println("Tên tôi là Duy");
        System.out.println("Tôi học khóa fullstack testing");

//        1. Khai báo biến
//        số (số nguyên, số thực, chuỗi, ký tự)
//        <kiểu dữ liệu> <tên biến>;
//        <kiểu dữ liệu> <tên biến> = <giá trị mặc định>;
        int soTestCase = 10;
        String ten = "Nguyễn Văn A";
        double thoiGian = 10.5;
        boolean isTrue = true;
        System.out.println(soTestCase);
        System.out.println(ten);
        System.out.println(thoiGian);
        System.out.println(isTrue);

//        ép kiểu
//        số thực -> số nguyên
        int a = (int) 10.5;
//        chuỗi -> số
        int timeout = Integer.parseInt("10");
//        số -> chuỗi
        String num = String.valueOf(10);

//        hằng số - biến lưu trữ giá trị không đổi
//        BASE_URL, TIMEOUT, USERNAME, TOKEN, ...
        final String BASE_URL = "https://demo5.cybersoft.edu.vn";

//        in chuột - 150000 - true
        String tenSanPham = "chuột";
        int giaTien = 150000;
        boolean isThanhToan = true;
        System.out.println(tenSanPham + "-" + giaTien + "-" + isThanhToan);

//        nhập dữ liệu từ bàn phím
//        => Scanner
//        B1: tạo đối tượng Scanner
//        Scanner scanner = new Scanner(System.in);
//        nhập dữ liệu từ bàn phím => label, thông báo cho user biết là nhập cái gì
//        System.out.println("Moi ban nhap so: ");
//        int number1 = Integer.parseInt(scanner.nextLine());
//        System.out.println(number1);
//
//        System.out.println("Moi ban nhap ho ten: ");
//        String name = scanner.nextLine();
//        System.out.println(name);
//        LƯU Ý: nếu vừa nhập số vừa nhập chữ
//        - dùng nextLine() để nhập chữ
//        - nơi nào dùng kiểu dữ liệu => convert về kiểu tương ứng
//        VD: Integer.parseInt(scanner.nextLine());
//        Double.parseDouble(scanner.nextLine());
//        Boolean.parseBoolean(scanner.nextLine());
//        System.out.println("Moi ban nhap so thuc: ");
//        double number2 = Double.parseDouble(scanner.nextLine());
//        System.out.println(number2);

//        2. toán tử
//        +, -, *, /(chia lấy nguyên), %(chia lấy dư)
        int num3 = 10;
        int num4 = 11;
        int sum = num3 + num4;
        System.out.println("Tổng 2 số num3 và num4 là: " + sum);
//        cách 2: không tạo biến sum, gắn trực tiếp trong println
        System.out.println("Tổng 2 số num3 và num4 là: " + (num3 +num4));
        num3 += 1; // num3 = num3 + 1
        num3 += 10; // num3 = num3 + 10
        num3++; // num3 = num3 + 1
        ++num3; // num3 = num3 + 1

        int num5 = 10;
        int num6 = num5++; // gán giá trị num5(10) cho num6(10), tăng num5 lên 1 đơn vị (11)
        System.out.println(num5); // 11
        System.out.println(num6); // 10

        int num7 = ++num5; // tăng num5 lên 1 đơn vị sau đó mới gán cho num7
        System.out.println(num7);
//        phép trừ tương tự
//        LƯU Ý: phép nhân và phép chia không có **, //, %%
//        num7 *= 2, num7 /= 2, num7 %= 2

//        phép toán logic
        int expected = 200;
        int actual = 400;
        boolean result1 = expected == actual; // false
        boolean result2 = expected != actual; // true
//        LƯU Ý: Các phép toán so sánh luôn đi kèm với condition statement
//        và toán tử ba ngôi (bản rút gọn của if-else)
//        nối nhiều điều kiện (&&, ||)
//        &&: chỉ TRUE khi các điều kiện đều là TRUE
//        ||: chỉ FALSE khi các điều kiện đều là FALSE
//        false || false = false, true || false = true, false || true = true
//        ! (phủ định) => làm gọn code
//        if (expected == false) => if (!expect)

//        if-else statement
//        Bài 1: kiểm tra tính chẵn lẻ của số nguyên
        int soNguyen = 10;
//        số chẵn là số chia hết cho 2 => soNguyen % 2 == 0
//        số lẻ => soNguyen % 2 != 0 hoặc soNguyen % 2 == 1
        kiemTraChanLe(soNguyen);

//        Bài 2: xếp loại học lực của học sinh dựa vào điểm trung bình
//        9 <= diemTB <= 10 => Xuat sac
//        8 <= diemTB <= 9 => Gioi
//        6.5 <= diemTB <= 8 => Kha
//        5 <= diemTB <= 6.5 => Trung binh
//        diemTB < 5 => Yeu
//        Cách 1: if - else if -...- else
        double diemTB = 10;
//        TH1: 9 -> 10
//        LƯU Ý: Java không hỗ trợ viết 9 <= diemTB <= 10
//        => tách thành 2 điều kiện. Do cần thỏa cả 2 điều kiện
//        => dùng && để nối 2 điều kiện
//        Tester cần phải kiểm tra 0 <= diemTB <= 10
//        neu ngoai range tren => bao loi

        xepLoaiHocLuc(diemTB);

//        Cách 2: switch case
        String browser = "chrome";
        switch (browser) {
            case "chrome":
                System.out.println("Moi ban dung trinh duyet Chrome");
                break;
            case "firefox":
                System.out.println("Moi ban dung trinh duyet Firefox");
                break;
            default:
                System.out.println("Moi ban dung trinh duyet khac");
        }
//        Bài 3: tìm số lớn nhất trong 3 số nguyên
        int so1 = 5;
        int so2 = 11;
        int so3 = 10;
//        maximum = 10
//        gán 1 số bất kỳ làm số "lớn nhất"
//        lấy số này và so sánh các số còn lại
//        nếu số đang xét > số "lớn nhất" => gán số đang xét là số "lớn nhất"
//        ngược lại => bỏ qua và xét tiếp các số còn lại
//        cách này sẽ dùng cho việc duyệt mảng số.....
        int maximum = soLonNhat(so1, so2, so3);
        System.out.println("So lon nhat la: " + maximum);
//        Viet ham
//        Hien tai: trong hàm main có qua nhiều dòng code, muốn chạy dòng code nào thì phải comment code ở chỗ khác...
//        => quá cồng kềnh, phức tạp, khó đọc
//        giải quyết: tách nhỏ các dòng code thành từng hàm riêng lẻ
//        muốn dùng thì gọi hàm
//        cú pháp:
//        <phạm vi truy cập: public (hay dùng), private, protected> <kiểu dữ liệu hàm> <tên hàm>(<chứa các tham số>)
//        logic code
    }

//    Bài 1: viết hàm kiểm tra tính chẵn lẻ của một số nguyên
//    nguyên tắc mô hình 3 khối
//    input - output - process
//    input: số nguyên -> int soNguyen -> tham số của hàm
//    output: tùy yêu cầu
//    - in true/false => boolean -> kiểu dữ liệu của hàm
//    - in thông báo => void
//    process:
//    soNguyen % 2 == 0 => số chẵn
//    ngược lại => số lẻ
    public static void kiemTraChanLe(int soNguyen) {
        if (soNguyen % 2 == 0) {
            System.out.println("So " + soNguyen + " la so chan");
        } else {
            System.out.println("So " + soNguyen + " la so le");
        }
    }

//    Bài 2: tìm số lớn nhất trong 3 số
//    input: 3 số nguyên, int so1, int so2, int so3
//    output: sô lớn nhất => kiểu dữ liệu: int
//    process: ...
    public static int soLonNhat(int so1, int so2, int so3) {
        int maximum = so1;
        if (so2 > maximum) {
            maximum = so2;
        }
        if (so3 > maximum) {
            maximum = so3;
        }
        return maximum;
    }

//    Bài 3: xếp loại học lực học sinh dựa vào diemTB
//    input: double diemTB
//    output: in ra học lực => void
//    process:
    public static void xepLoaiHocLuc(double diemTB) {
        if (9 <= diemTB && diemTB <= 10) {
            System.out.println("Xuat sac");
        } else if (8 <= diemTB && diemTB <= 9) {
            System.out.println("Gioi");
        } else if (6.5 <= diemTB && diemTB <= 8) {
            System.out.println("Kha");
        } else if (5 <= diemTB && diemTB <= 6.5) {
            System.out.println("Trung binh");
        } else {
            System.out.println("Yeu");
        }
    }
}