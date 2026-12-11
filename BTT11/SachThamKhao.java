
import java.time.LocalDate;

public class SachThamKhao extends Sach {

    private double thue;

    public SachThamKhao(String maSach, LocalDate ngayNhap,
            double donGia, int soLuong,
            String nhaXuatBan, double thue) {

        super(maSach, ngayNhap, donGia, soLuong, nhaXuatBan);
        this.thue = thue;
    }

    public double getThue() {
        return thue;
    }

    @Override
    public double tinhThanhTien() {
        return soLuong * donGia + thue;
    }
}
