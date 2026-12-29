public class BookingPage extends BasePage{
    private int pricePerNight;
    private int total;

//    Lưu ý: khi kế thừa class cha
//    => class con bắt buộc phải kế thừa hàm khởi tạo của khóa cha
    public BookingPage (String url) {
//        super: kế thừa các hàm của class cha
        super(url);
    }

//    để truy cập (gán value, lấy value) attribute
//    => dùng hàm trung gian (setter, getter) để tương tác

    public int getPricePerNight() {
        return pricePerNight;
    }

    public void setPricePerNight(int pricePerNight) {
//        hàm này giúp kiểm tra dữ liệu trước khi gắn cho attribute
        if (pricePerNight > 0)
            this.pricePerNight = pricePerNight;
    }

    public void booking(int nights) {
        if (nights > 0) {
            total = pricePerNight * nights;
        }
    }

    public int getTotal() {
        return total;
    }

    public void setTotal(int total) {
        this.total = total;
    }
}
