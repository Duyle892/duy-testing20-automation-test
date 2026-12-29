package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void login() throws InterruptedException {
//        B1: Mở trình duyệt Chrome
        WebDriver driver = new ChromeDriver();
//        B2: Phóng to cửa sổ trình duyệt
        driver.manage().window().maximize();
//        B3: Mở trang web
        driver.get("https://demo5.cybersoft.edu.vn/");
//        B4: Tìm icon avatar
//        <img class="h-10" src="https://cdn-icons-png.flaticon.com/512/6596/6596121.png">
//        từ code HTML => lấy được địa chỉ thẻ thông qua selenium
//        => dùng by để lưu trục địa chỉ thẻ HTML (img)
        Thread.sleep(2000);
//        By avatar = By.xpath("//img[@src=\"https://cdn-icons-png.flaticon.com/512/6596/6596121.png\"]");
        By avatar = By.xpath("//img[@class='h-10']");
//        cần có đối tượng để tìm thẻ trên HTML dựa vào địa chỉ
//        WebElement để đại diện cho thẻ HTML
        WebElement avatarEle = driver.findElement(avatar);
        avatarEle.click();

//        B5: Tìm nút Đăng nhập và click vào đó
//        <button class="block text-center px-5 w-full rounded py-2 text-sm text-gray-700 hover:bg-gray-300 ">Đăng nhập</button>
//        Lưu ý: Không nên copy toàn bộ các class css vì nó rất dễ thay đổi
//        Giải pháp thay thế: tìm theo text (nội dung)
        Thread.sleep(2000);
        By loginMenu = By.xpath("//button[text()='Đăng nhập']");
        WebElement loginEle = driver.findElement(loginMenu);
        loginEle.click();

//        B6: Tìm element ô input email và điền email trong đăng nhập
//        <input type="text" id="email" name="email" class="bg-gray-50 border border-gray-300 text-gray-900 text-sm rounded-lg focus:ring-blue-500 focus:border-blue-500 block w-full p-2.5 " placeholder="Vui lòng nhập tài khoản" value="" data-listener-added_a98e737a="true">
        Thread.sleep(2000);
        By emailInput = By.id("email");
        WebElement emailEle = driver.findElement(emailInput);
        emailEle.sendKeys("admin@gmail.com");;

//        B7: Tìm element ô input password và điền password trong đăng nhập
//        <input type="password" id="password" name="password" class="bg-gray-50 border border-gray-300 text-gray-900 text-sm rounded-lg focus:ring-blue-500 focus:border-blue-500 block w-full p-2.5 " placeholder="Vui lòng nhập mật khẩu" value="" data-listener-added_a98e737a="true">
        Thread.sleep(2000);
        By passwordInput = By.id("password");
        WebElement passEle = driver.findElement(passwordInput);
        passEle.sendKeys("123456");

//        B8: click vào nút đăng nhập sau khi điền email và password
//        <button type="submit" class="py-2 px-5 bg-black ml-5 text-white rounded-md hover:bg-opacity-70 duration-500">Đăng nhập</button>
        Thread.sleep(1000);
        By loginBtn = By.xpath("//button[text() ='Đăng nhập' and @type='submit']");
        WebElement loginBtnEle = driver.findElement(loginBtn);
        loginBtnEle.click();

        Thread.sleep(2000);
//        vì selenium chạy rất nhanh
//        muốn dừng lại để xem kết quả
//        Thread.sleep();

//        Cuối cùng: Tắt trình duyệt
        driver.quit();
    }

    public static void register() throws InterruptedException {
//        B1: Tạo môi trường Chrome
        WebDriver driver = new ChromeDriver();
//        B2: setup Chrome: chỉnh maximum size màn hình
        driver.manage().window().maximize();
//        B3: mở trang web
        driver.get("https://demo5.cybersoft.edu.vn/");
        Thread.sleep(2000);
//        B4: Click vào icon user
        By avatar = By.xpath("//img[@class='h-10']");
        WebElement avatarEle = driver.findElement(avatar);
        avatarEle.click();
        Thread.sleep(2000);
//        B5: click vào nút đăng ký
        By registerMenu = By.xpath("//button[text()='Đăng ký']");
        WebElement registerEle = driver.findElement(registerMenu);
        registerEle.click();
        Thread.sleep(2000);
//        B6: điền email vào ô input email

        driver.quit();
    }

    public static void main(String[] args) throws InterruptedException {
//        login();
        register();
    }
}