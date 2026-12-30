
public class SachThamKhao extends Sach implements ITinhTien {

    private double thue;

    public SachThamKhao() {
        super();
    }

    public SachThamKhao(String maSach, String tenSach,
            String nhaXuatBan, int namXuatBan,
            int soLuong, double donGia,
            double thue) {

        super(maSach, tenSach, nhaXuatBan,
                namXuatBan, soLuong, donGia);
        this.thue = thue;
    }

    public double getThue() {
        return thue;
    }

    public void setThue(double thue) {
        this.thue = thue;
    }

    @Override
    public double tinhThanhTien() {
        return getDonGia() * getSoLuong() * (1 + thue / 100);
    }

    @Override
    public String toString() {
        return "\n--- SÁCH THAM KHẢO ---\n"
                + super.toString()
                + "\nThuế: " + thue + "%"
                + "\nThành tiền: "
                + String.format("%,.0f", tinhThanhTien());
    }
}
