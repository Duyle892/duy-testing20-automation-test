public class LoginTest extends BaseTest {
    public void testLoginSuccess() {
//        Lưu ý: vì chưa apply selenium
//        gọi hàm khởi tạo của class cha
        LoginTest loginTest = new LoginTest();

        LoginPage loginPage = new LoginPage();
        loginPage.goToPage();
        loginPage.login("admin", "admin123");
//        screenshot là hàm của class cha
        screenshot("login success");
        System.out.println(loginPage.checkLoginSuccess());

        loginTest.tearDown();
    }
}
