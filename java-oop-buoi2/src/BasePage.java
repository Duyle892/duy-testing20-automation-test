public class BasePage {
    private String url;

    public BasePage(String url) {
        this.url = url;
    }

    public void open() {
        System.out.println("Opening " + url);
    }
}
