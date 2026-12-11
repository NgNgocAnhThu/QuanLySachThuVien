
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Scanner;

public class BTT11 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        DateTimeFormatter dinhDang
                = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        ArrayList<Sach> dsSach = new ArrayList<>();

        System.out.print("Nhap so luong sach: ");
        int n = Integer.parseInt(sc.nextLine());

        // NHAP DANH SACH SACH
        for (int i = 0; i < n; i++) {

            System.out.println("\n--- NHAP SACH THU " + (i + 1) + " ---");

            System.out.print("Nhap ma sach: ");
            String maSach = sc.nextLine();

            System.out.print("Nhap ngay nhap (dd/MM/yyyy): ");
            LocalDate ngayNhap
                    = LocalDate.parse(sc.nextLine(), dinhDang);

            System.out.print("Nhap don gia: ");
            double donGia = Double.parseDouble(sc.nextLine());

            System.out.print("Nhap so luong: ");
            int soLuong = Integer.parseInt(sc.nextLine());

            System.out.print("Nhap nha xuat ban: ");
            String nhaXuatBan = sc.nextLine();

            System.out.println("1. Sach giao khoa");
            System.out.println("2. Sach tham khao");
            System.out.print("Chon loai sach: ");

            int loai = Integer.parseInt(sc.nextLine());

            if (loai == 1) {

                System.out.print("Nhap tinh trang (moi/cu): ");
                String tinhTrang = sc.nextLine();

                SachGiaoKhoa sgk = new SachGiaoKhoa(
                        maSach, ngayNhap, donGia,
                        soLuong, nhaXuatBan, tinhTrang
                );

                dsSach.add(sgk);

            } else if (loai == 2) {

                System.out.print("Nhap thue: ");
                double thue = Double.parseDouble(sc.nextLine());

                SachThamKhao stk = new SachThamKhao(
                        maSach, ngayNhap, donGia,
                        soLuong, nhaXuatBan, thue
                );

                dsSach.add(stk);

            } else {

                System.out.println("Loai sach khong hop le!");
                i--;
            }
        }

        // XUAT DANH SACH SACH
        System.out.println("\n----DANH SACH SACH ----");

        for (Sach s : dsSach) {

            System.out.println("\nMa sach: " + s.getMaSach());
            System.out.println("Ngay nhap: "
                    + s.getNgayNhap().format(dinhDang));
            System.out.println("Don gia: " + s.getDonGia());
            System.out.println("So luong: " + s.getSoLuong());
            System.out.println("Nha xuat ban: " + s.getNhaXuatBan());

            if (s instanceof SachGiaoKhoa) {

                SachGiaoKhoa sgk = (SachGiaoKhoa) s;

                System.out.println("Loai sach: Sach giao khoa");
                System.out.println("Tinh trang: " + sgk.getTinhTrang());

            } else if (s instanceof SachThamKhao) {

                SachThamKhao stk = (SachThamKhao) s;

                System.out.println("Loai sach: Sach tham khao");
                System.out.println("Thue: " + stk.getThue());
            }

            System.out.println("Thanh tien: " + s.tinhThanhTien());
        }

        // TINH TONG TIEN
        double tongTien = 0;

        for (Sach s : dsSach) {
            tongTien += s.tinhThanhTien();
        }

        System.out.println("\n--- TONG TIEN ---");
        System.out.println("Tong tien tat ca sach: " + tongTien);

        sc.close();
    }
}
