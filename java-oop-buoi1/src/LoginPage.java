public class LoginPage {
//    thuộc tính
//    inputPassword, loginBtn,...
    String inputUsername;
    String inputPassword;
    String loginBtn;

//    hàm khởi tạo đối tượng
//    gắn giá trị cho các thuộc tính
//    chức năng (automation test)
//    - thiết lập cài đặt môi trường để chạy test case
//     + browser nào
//     + kích thước màn hình
//     + device nào (desktop, android, ios, ...)
//     + chạy ngầm (CI pipeline) hay muốn tạo browser chạy test
//    hàm khởi tạo không tham số
    public LoginPage() {
        System.out.println("setup môi trường test");
    }

//    hàm khởi tạo có tham số
    public LoginPage(String username, String password) {
        System.out.println("setup môi trường test");
        inputUsername = username;
        inputPassword = password;
    }

    public void goToPage() {
        System.out.println("Go to login page");
    }

//    tạo tham số username; password để LoginTest truyền thông tin vào
    public void login(String username, String password) {
        System.out.println("Fill username: " + username );
        inputUsername = username;

        System.out.println("Fill password: " + password);
        inputPassword = password;

        System.out.println("Click loginBtn");
    }

//    hàm để kiểm tra kết quả thực tế (actual) và kết quả mong đợi (expected)
//    kết quả trả về => boolean
    public boolean checkLoginSuccess() {
        System.out.println("Check login success");
        return true;
    }
}
