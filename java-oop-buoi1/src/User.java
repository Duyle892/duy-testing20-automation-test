public class User {
//    liệt kê các thuộc tính - biến
    int id;
    String fullName;
    String email;
    String password;
//    mặc định hàm đang ở chế độ private => muốn nơi khác dùng => public
//    method - hàm
    void xuatThongTin() {
        System.out.println("ID: " + id);
        System.out.println("Full name: " + fullName);
        System.out.println("Email: " + email);
        System.out.println("Password: " + password);
    }
}
