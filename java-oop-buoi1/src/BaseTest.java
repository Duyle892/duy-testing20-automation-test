public class BaseTest {
//    thuộc tính chung
    String browser;
    String browserWait;

    public BaseTest() {
        System.out.println("setup môi trường test");
        System.out.println("setup browser");
        System.out.println("setup browserWait");
        System.out.println("setup driver");
        System.out.println("kích thước màn hình");
        browser = "chrome";
        browserWait = "60";
    }

    public void highlight(String element) {
        System.out.println("highlight: " + element);
    }

//    chụp màn hình qua mỗi step
    public void screenshot(String name) {
        System.out.println("screenshot: " + name);
    }

//    sau khi chạy xong test case thì phải clear môi trường
    public void tearDown() {
        System.out.println("tearDown");
    }
}
