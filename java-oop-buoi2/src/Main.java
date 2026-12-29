//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
//        giả lập class Main là class test
        BookingPage bookingPage = new BookingPage("http://demo5.com/booking");
        bookingPage.open();
        bookingPage.setPricePerNight(300000);
        bookingPage.booking(2);

//        kiểm tra actual và expected
        int actual = bookingPage.getTotal();
        if (actual == 700000) {
            System.out.println("Test passed");
        } else {
            System.out.println("Test failed");
        }
    }
}