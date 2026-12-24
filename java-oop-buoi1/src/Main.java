//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
//        tạo đối tượng User -> object
        User user1 = new User();
        user1.email = "abc@gmail.com";
        user1.id = 1;
        user1.fullName = "Nguyen Van A";
        user1.password = "123";
        System.out.println(user1.email);
        System.out.println(user1.id);
        System.out.println("xuất thông tin");
        user1.xuatThongTin();

//        giả lập class chuyên để test
        LoginPage loginPage = new LoginPage();
        loginPage.goToPage();
        loginPage.login("admin", "123456");
        System.out.println(loginPage.checkLoginSuccess());

        RegisterPage registerPage = new RegisterPage();
        registerPage.goToPage();
        registerPage.register("duy", "250405", "250405", "Duy Le", "duy@gmail.com");
        System.out.println(registerPage.checkRegisterSuccess());

        System.out.println("=================");
        LoginTest loginTest = new LoginTest();
        loginTest.testLoginSuccess();
    }
}