
import java.util.Scanner;

public abstract class Sach {

    private String maSach;
    private String tenSach;
    private String nhaXuatBan;
    private int namXuatBan;
    private int soLuong;
    private double donGia;
    protected static Scanner sc = new Scanner(System.in);

    // Constructor
    public Sach() {
    }

    public Sach(String maSach, String tenSach, String nhaXuatBan,
            int namXuatBan, int soLuong, double donGia) {
        this.maSach = maSach;
        this.tenSach = tenSach;
        this.nhaXuatBan = nhaXuatBan;
        this.namXuatBan = namXuatBan;
        this.soLuong = soLuong;
        this.donGia = donGia;
    }

    public void nhap() {
        System.out.print("Nhập mã sách: ");
        maSach = sc.nextLine();

        System.out.print("Nhập tên sách: ");
        tenSach = sc.nextLine();

        System.out.print("Nhập nhà xuất bản: ");
        nhaXuatBan = sc.nextLine();

        System.out.print("Nhập năm xuất bản: ");
        namXuatBan = Integer.parseInt(sc.nextLine());

        System.out.print("Nhập số lượng: ");
        soLuong = Integer.parseInt(sc.nextLine());

        System.out.print("Nhập đơn giá: ");
        donGia = Double.parseDouble(sc.nextLine());
    }

    // Getter
    public String getMaSach() {
        return maSach;
    }

    public String getTenSach() {
        return tenSach;
    }

    public String getNhaXuatBan() {
        return nhaXuatBan;
    }

    public int getNamXuatBan() {
        return namXuatBan;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public double getDonGia() {
        return donGia;
    }

    // Setter
    public void setMaSach(String maSach) {
        this.maSach = maSach;
    }

    public void setTenSach(String tenSach) {
        this.tenSach = tenSach;
    }

    public void setNhaXuatBan(String nhaXuatBan) {
        this.nhaXuatBan = nhaXuatBan;
    }

    public void setNamXuatBan(int namXuatBan) {
        this.namXuatBan = namXuatBan;
    }

    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong;
    }

    public void setDonGia(double donGia) {
        this.donGia = donGia;
    }

    // Phương thức trừu tượng
    public abstract double tinhThanhTien();

    // Hiển thị thông tin chung
    @Override
    public String toString() {
        return "Mã sách: " + maSach
                + "\nTên sách: " + tenSach
                + "\nNhà xuất bản: " + nhaXuatBan
                + "\nNăm xuất bản: " + namXuatBan
                + "\nSố lượng: " + soLuong
                + "\nĐơn giá: " + String.format("%,.0f", donGia);
    }
}
