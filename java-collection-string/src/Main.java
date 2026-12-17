//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<Integer> arr = List.of(4, 1, 5, 8, 3);

//        đếm số phần tử
        System.out.println(arr.size());
//        muốn lấy phần tử
        System.out.println(arr.get(0));
//        kiểm tra xem phần tử có nằm trong arr không
        System.out.println(arr.contains(5));
//        lấy 1 nhóm các phần tử trong arr
        System.out.println(arr.subList(1, 3));
//        thêm, xóa, sửa, hiển thị
//        => ArrayList
        List<Integer> list = new ArrayList<>();
        list.add(5); // thêm phần tử vào cuối array
        list.add(6);
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        System.out.println(list);

//        xóa
        list.remove(0); // xoá phần tử đầu tiên của mảng
        System.out.println(list);
        list.remove(Integer.valueOf(2)); // vì số 2 không phải Object nên phải convert về Object (Integer)
        System.out.println(list);

//        xóa theo điều kiện cho trước
//        x -> x % 2 == 0 => lambda function
        list.removeIf(x -> x % 2 == 0);
        System.out.println(list);

//        sửa
//        tham số 1: index của phần tử muốn sửa
//        tham số 2: giá trị (value) mới
        list.set(0, 4);
        System.out.println(list);

//        sort, tìm kiếm
        Collections.sort(list); // default sắp xếp tăng dần
        System.out.println(list);

        Collections.sort(list, Collections.reverseOrder()); // sort giảm dần
        System.out.println(list);
//        Lưu ý: dùng collection.sort sẽ làm thay đổi thứ tự phần tử của mảng
//        Muốn giữ lại arr gốc => stream
        List<Integer> copyArr = list.stream().sorted().toList();
        System.out.println("Mảng gốc: " + list);
        System.out.println("Mảng sau khi sort: " + copyArr);

//        Xử lý chuỗi
//        String => không thể sửa dữ liệu
//        StringBuilder => được phép sửa dữ liệu

        StringBuilder sb = new StringBuilder("Hello World");
        System.out.println(sb.length());  // đếm ký tự
        System.out.println(sb.charAt(0)); // lấy ký tự thứ i trong chuỗi
//        cắt chuỗi
//        1. lấy chuỗi từ vị trí thứ 0 -> 4
//        tham số 1: index bắt đầu lấy ký tự
//        tham số 2: lấy bao nhiêu ký tự
        System.out.println(sb.substring(0, 5));
//        Lưu ý: nếu không truyền tham số 2 => lấy từ index i và lấy hết
        System.out.println(sb.substring(6));

//        in hoa, in thường => convert String
        String str = sb.toString();
        System.out.println(str.toUpperCase());
        System.out.println(str.toLowerCase());

//        so sánh chuỗi => dùng equals (có phân biệt hoa ,thường)
//        hoặc equalsIgnoreCase (không phân biệt, hoa thường)
        System.out.println(str.equalsIgnoreCase("hello world"));
//        trong automation test dùng khá nhiều
//        dùng trong trường hợp là test nhiều data

//        BTVN
//        Bài 1: Xóa nguyên âm của 1 chuỗi
//        input: String
//        output: String
//        process: dùng vòng lặp để duyệt từng ký tự trong chuỗi
//        nếu ký tự đang xét nằm trong bộ nguyên âm (u,e,o,a,i)
//        => xóa
//        ngược lại => bỏ qua
//        dùng StringBuilder để xóa, sửa chuỗi
        System.out.println("Bài 1: Xóa nguyên âm");
        String str1 = "Hello World";
        System.out.println(xoaNguyenAm(str1));

//        Bài 4: đếm số từ của 1 chuỗi
//        VD: Xin chào các bạn => 4
//        B1: clean chuỗi:
//        xóa space ở 2 đầu của chuỗi => trim()
//        xóa space thừa giữa 2 từ => \\s+
//        split() để tách từ 1 chuỗi => 1 mảng các chuỗi
//        Xin chào các bạn => ["xin", "chao", "cac", "ban"]
//        size() để đếm số phần tử
//        input: String
//        output: int
        System.out.println("Bài 4: đếm số từ của 1 chuỗi");
        System.out.println(demSoTu(str1));
        String str2 = "    ";
        System.out.println(demSoTu(str2));

//        Bài 5: in hoa chữ cái đầu tiên của mỗi từ
        String str3 = "Xin chào các bạn";
        System.out.println("Bài 5:");
        System.out.println(bai5(str3));

//        Bài 7: kiểm tra chuỗi đối xứng
//        input: String
//        output: boolean
//        process:
//        int trai = 0; int phai = s.length - 1
//        Đk dùng khi trái và phải chưa dung nhau: trai < phai
//        while (trai < phai)
        System.out.println("Bài 7: kiểm tra chuỗi đối xứng");
        String str4 = "madam";
        System.out.println(doiXung(str4));
        String str5 = "hello";
        System.out.println(doiXung(str5));
    }

    public static String xoaNguyenAm(String str) {
        StringBuilder sb = new StringBuilder();
        String nguyen_am = "aeiouAEIOU";
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
//            -1 nghĩa là không tìm thấy
            if (nguyen_am.indexOf(c) == -1) {
                sb.append(c);
            }
        }
        return sb.toString(); // ép về dạng String
    }

    public static int demSoTu(String str) {
//        dùng split để tách từ 1 chuỗi => 1 mảng các chuỗi
        if (str.isBlank()) return 0;
        String[] arr = str.trim().split("\\s+");
        return arr.length;
    }

    public static String bai5(String str) {
        if (str.isBlank()) return "";
        StringBuilder sb = new StringBuilder();
        String[] arrStr = str.trim().split("\\s+");
//        để duyệt từng từ trong mảng => for cải tiến
        for (String s: arrStr) {
//            lấy ký tự đầu tiên của mỗi từ và in hoa
//            char => Character
            Character c = Character.toUpperCase(s.charAt(0));
            sb.append(c).append(" ");
        }
        return sb.toString();
    }

    public static boolean doiXung(String str) {
        int trai = 0;
        int phai = str.length() - 1;
        while (trai < phai) {
            if (str.charAt(trai) != str.charAt(phai)) return false;
            trai++;
            phai--;
        }
        return true;
    }
}