
public class SachGiaoKhoa extends Sach implements ITinhTien {

    private String tinhTrang;

    public SachGiaoKhoa() {
        super();
    }

    public SachGiaoKhoa(String maSach, String tenSach,
            String nhaXuatBan, int namXuatBan,
            int soLuong, double donGia,
            String tinhTrang) {

        super(maSach, tenSach, nhaXuatBan,
                namXuatBan, soLuong, donGia);
        this.tinhTrang = tinhTrang;
    }

    public String getTinhTrang() {
        return tinhTrang;
    }

    public void setTinhTrang(String tinhTrang) {
        this.tinhTrang = tinhTrang;
    }

    @Override
    public double tinhThanhTien() {
        double thanhTien = getDonGia() * getSoLuong();

        if (tinhTrang.equalsIgnoreCase("Moi")) {
            thanhTien = thanhTien * 0.95;
        }

        return thanhTien;
    }

    @Override
    public String toString() {
        return "\n--- SÁCH GIÁO KHOA ---\n"
                + super.toString()
                + "\nTình trạng: " + tinhTrang
                + "\nThành tiền: "
                + String.format("%,.0f", tinhThanhTien());
    }
}
