
import java.util.Scanner;

public class main {

    static Scanner sc = new Scanner(System.in);
    static DSSach ds = new DSSach();

    // Nhập sách giáo khoa
    public static SachGiaoKhoa nhapSachGiaoKhoa() {
        System.out.println("\n--- NHAP SACH GIAO KHOA ---");

        System.out.print("Nhap ma sach: ");
        String maSach = sc.nextLine();

        System.out.print("Nhap ten sach: ");
        String tenSach = sc.nextLine();

        System.out.print("Nhap nha xuat ban: ");
        String nhaXuatBan = sc.nextLine();

        System.out.print("Nhap nam xuat ban: ");
        int namXuatBan = Integer.parseInt(sc.nextLine());

        System.out.print("Nhap so luong: ");
        int soLuong = Integer.parseInt(sc.nextLine());

        System.out.print("Nhap don gia: ");
        double donGia = Double.parseDouble(sc.nextLine());

        System.out.print("Nhap tinh trang (Moi/Cu): ");
        String tinhTrang = sc.nextLine();

        return new SachGiaoKhoa(maSach, tenSach, nhaXuatBan,
                namXuatBan, soLuong, donGia, tinhTrang);
    }

    // Nhập sách tham khảo
    public static SachThamKhao nhapSachThamKhao() {
        System.out.println("\n--- NHAP SACH THAM KHAO ---");

        System.out.print("Nhap ma sach: ");
        String maSach = sc.nextLine();

        System.out.print("Nhap ten sach: ");
        String tenSach = sc.nextLine();

        System.out.print("Nhap nha xuat ban: ");
        String nhaXuatBan = sc.nextLine();

        System.out.print("Nhap nam xuat ban: ");
        int namXuatBan = Integer.parseInt(sc.nextLine());

        System.out.print("Nhap so luong: ");
        int soLuong = Integer.parseInt(sc.nextLine());

        System.out.print("Nhap don gia: ");
        double donGia = Double.parseDouble(sc.nextLine());

        System.out.print("Nhap thue (%): ");
        double thue = Double.parseDouble(sc.nextLine());

        return new SachThamKhao(maSach, tenSach, nhaXuatBan,
                namXuatBan, soLuong, donGia, thue);
    }

    // Thêm sách giáo khoa
    public static void themSachGiaoKhoa() {
        SachGiaoKhoa sach = nhapSachGiaoKhoa();

        try {
            ds.themSach(sach);
        } catch (Exception e) {
            System.out.println("Loi: " + e.getMessage());
        }
    }

    // Thêm sách tham khảo
    public static void themSachThamKhao() {
        SachThamKhao sach = nhapSachThamKhao();

        try {
            ds.themSach(sach);
        } catch (Exception e) {
            System.out.println("Loi: " + e.getMessage());
        }
    }

    // Hiển thị danh sách
    public static void hienThiDanhSach() {
        ds.hienThiDanhSach();
    }

    // Tìm sách theo mã
    public static void timSach() {
        System.out.print("Nhap ma sach can tim: ");
        String ma = sc.nextLine();

        Sach sach = ds.timSach(ma);

        if (sach != null) {
            System.out.println("Tim thay sach:");
            System.out.println(sach);
        } else {
            System.out.println("Khong tim thay sach!");
        }
    }

    // Sửa thông tin sách
    public static void suaSach() {
        System.out.print("Nhap ma sach can sua: ");
        String ma = sc.nextLine();

        Sach sach = ds.timSach(ma);

        if (sach == null) {
            System.out.println("Khong tim thay sach can sua!");
            return;
        }

        System.out.println("Nhap thong tin moi:");

        System.out.print("Nhap ten sach: ");
        String tenSach = sc.nextLine();

        System.out.print("Nhap nha xuat ban: ");
        String nhaXuatBan = sc.nextLine();

        System.out.print("Nhap nam xuat ban: ");
        int namXuatBan = Integer.parseInt(sc.nextLine());

        System.out.print("Nhap so luong: ");
        int soLuong = Integer.parseInt(sc.nextLine());

        System.out.print("Nhap don gia: ");
        double donGia = Double.parseDouble(sc.nextLine());

        try {
            ds.suaSach(ma, tenSach, nhaXuatBan,
                    namXuatBan, soLuong, donGia);
        } catch (Exception e) {
            System.out.println("Loi: " + e.getMessage());
        }
    }

    // Xóa sách
    public static void xoaSach() {
        System.out.print("Nhap ma sach can xoa: ");
        String ma = sc.nextLine();

        try {
            ds.xoaSach(ma);
        } catch (Exception e) {
            System.out.println("Loi: " + e.getMessage());
        }
    }

    // Thống kê tổng tiền
    public static void thongKe() {
        System.out.println("\n--- THONG KE SACH ---");

        System.out.printf("Tong tien sach giao khoa: %,.0f%n",
                ds.tongTienSachGiaoKhoa());

        System.out.printf("Tong tien sach tham khao: %,.0f%n",
                ds.tongTienSachThamKhao());

        System.out.printf("Tong tien tat ca sach: %,.0f%n",
                ds.tongTienTatCa());

        System.out.printf("Trung binh don gia sach tham khao: %,.0f%n",
                ds.trungBinhDonGiaSachThamKhao());
    }

    // Xuất sách giáo khoa theo nhà xuất bản
    public static void xuatSachTheoNhaXuatBan() {
        System.out.print("Nhap ten nha xuat ban: ");
        String nxb = sc.nextLine();

        ds.xuatSachTheoNhaXuatBan(nxb);
    }

    // Ghi file
    public static void ghiFile() {
        ds.ghiFile("SACH.TXT");
    }

    // Đọc file
    public static void docFile() {
        ds.docFile("SACH.TXT");
    }

    // Hàm main
    public static void main(String[] args) {
        int chon = -1;

        do {
            System.out.println("\n========== QUAN LY THU VIEN ==========");
            System.out.println("1. Them sach giao khoa");
            System.out.println("2. Them sach tham khao");
            System.out.println("3. Hien thi danh sach sach");
            System.out.println("4. Tim sach theo ma");
            System.out.println("5. Sua thong tin sach");
            System.out.println("6. Xoa sach theo ma");
            System.out.println("7. Thong ke sach");
            System.out.println("8. Xuat sach theo nha xuat ban");
            System.out.println("9. Ghi danh sach vao file");
            System.out.println("10. Doc danh sach tu file");
            System.out.println("0. Thoat");
            System.out.println("======================================");
            System.out.print("Nhap lua chon: ");

            try {
                chon = Integer.parseInt(sc.nextLine());

                switch (chon) {
                    case 1:
                        themSachGiaoKhoa();
                        break;

                    case 2:
                        themSachThamKhao();
                        break;

                    case 3:
                        hienThiDanhSach();
                        break;

                    case 4:
                        timSach();
                        break;

                    case 5:
                        suaSach();
                        break;

                    case 6:
                        xoaSach();
                        break;

                    case 7:
                        thongKe();
                        break;

                    case 8:
                        xuatSachTheoNhaXuatBan();
                        break;

                    case 9:
                        ghiFile();
                        break;

                    case 10:
                        docFile();
                        break;

                    case 0:
                        System.out.println("Da thoat chuong trinh!");
                        break;

                    default:
                        System.out.println("Lua chon khong hop le!");
                }

            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap dung kieu du lieu!");
            } catch (Exception e) {
                System.out.println("Loi: " + e.getMessage());
            }

        } while (chon != 0);

        sc.close();
    }
}
