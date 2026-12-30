
import java.io.*;
import java.util.ArrayList;

public class DSSach {

    private ArrayList<Sach> dsSach = new ArrayList<>();

    // Lấy danh sách sách
    public ArrayList<Sach> getDsSach() {
        return dsSach;
    }

    // Tìm sách theo mã
    public Sach timSach(String maSach) {
        for (Sach s : dsSach) {
            if (s.getMaSach().equalsIgnoreCase(maSach)) {
                return s;
            }
        }
        return null;
    }

    // Thêm sách
    public void themSach(Sach s) throws Exception {
        if (timSach(s.getMaSach()) != null) {
            throw new Exception("Mã sách đã tồn tại!");
        }

        dsSach.add(s);
        System.out.println("Thêm sách thành công!");
    }

    // Xóa sách
    public void xoaSach(String maSach) throws Exception {
        Sach s = timSach(maSach);

        if (s == null) {
            throw new Exception("Không tìm thấy sách cần xóa!");
        }

        dsSach.remove(s);
        System.out.println("Xóa sách thành công!");
    }

    // Sửa thông tin sách
    public void suaSach(String maSach, String tenSach,
            String nhaXuatBan, int namXuatBan,
            int soLuong, double donGia) throws Exception {

        Sach s = timSach(maSach);

        if (s == null) {
            throw new Exception("Không tìm thấy sách cần sửa!");
        }

        s.setTenSach(tenSach);
        s.setNhaXuatBan(nhaXuatBan);
        s.setNamXuatBan(namXuatBan);
        s.setSoLuong(soLuong);
        s.setDonGia(donGia);

        System.out.println("Cập nhật sách thành công!");
    }

    // Hiển thị danh sách
    public void hienThiDanhSach() {
        if (dsSach.isEmpty()) {
            System.out.println("Danh sách sách trống!");
            return;
        }

        for (Sach s : dsSach) {
            System.out.println(s);
            System.out.println("----------------------------");
        }
    }

    // Tính tổng tiền sách giáo khoa
    public double tongTienSachGiaoKhoa() {
        double tong = 0;

        for (Sach s : dsSach) {
            if (s instanceof SachGiaoKhoa) {
                tong += s.tinhThanhTien();
            }
        }

        return tong;
    }

    // Tính tổng tiền sách tham khảo
    public double tongTienSachThamKhao() {
        double tong = 0;

        for (Sach s : dsSach) {
            if (s instanceof SachThamKhao) {
                tong += s.tinhThanhTien();
            }
        }

        return tong;
    }

    // Tính tổng tiền tất cả sách
    public double tongTienTatCa() {
        double tong = 0;

        for (Sach s : dsSach) {
            tong += s.tinhThanhTien();
        }

        return tong;
    }

    // Tính trung bình đơn giá sách tham khảo
    public double trungBinhDonGiaSachThamKhao() {
        double tong = 0;
        int dem = 0;

        for (Sach s : dsSach) {
            if (s instanceof SachThamKhao) {
                tong += s.getDonGia();
                dem++;
            }
        }

        if (dem == 0) {
            return 0;
        }

        return tong / dem;
    }

    // Xuất sách giáo khoa theo nhà xuất bản
    public void xuatSachTheoNhaXuatBan(String nhaXuatBan) {
        boolean timThay = false;

        for (Sach s : dsSach) {
            if (s instanceof SachGiaoKhoa
                    && s.getNhaXuatBan().equalsIgnoreCase(nhaXuatBan)) {

                System.out.println(s);
                timThay = true;
            }
        }

        if (!timThay) {
            System.out.println("Không tìm thấy sách giáo khoa của nhà xuất bản này!");
        }
    }

    // Ghi dữ liệu vào file
    public void ghiFile(String tenFile) {
        try (BufferedWriter bw = new BufferedWriter(
                new FileWriter(tenFile))) {

            for (Sach s : dsSach) {
                String dong = "";

                if (s instanceof SachGiaoKhoa) {
                    SachGiaoKhoa sgk = (SachGiaoKhoa) s;

                    dong = "SGK|" + sgk.getMaSach()
                            + "|" + sgk.getTenSach()
                            + "|" + sgk.getNhaXuatBan()
                            + "|" + sgk.getNamXuatBan()
                            + "|" + sgk.getSoLuong()
                            + "|" + sgk.getDonGia()
                            + "|" + sgk.getTinhTrang();

                } else if (s instanceof SachThamKhao) {
                    SachThamKhao stk = (SachThamKhao) s;

                    dong = "STK|" + stk.getMaSach()
                            + "|" + stk.getTenSach()
                            + "|" + stk.getNhaXuatBan()
                            + "|" + stk.getNamXuatBan()
                            + "|" + stk.getSoLuong()
                            + "|" + stk.getDonGia()
                            + "|" + stk.getThue();
                }

                bw.write(dong);
                bw.newLine();
            }

            System.out.println("Ghi file thành công!");

        } catch (IOException e) {
            System.out.println("Lỗi ghi file: " + e.getMessage());
        }
    }

    // Đọc dữ liệu từ file
    public void docFile(String tenFile) {
        dsSach.clear();

        try (BufferedReader br = new BufferedReader(
                new FileReader(tenFile))) {

            String dong;

            while ((dong = br.readLine()) != null) {
                try {
                    String[] a = dong.split("\\|", -1);

                    if (a.length != 8) {
                        throw new IllegalArgumentException("Sai định dạng dòng!");
                    }

                    String ma = a[1];
                    String ten = a[2];
                    String nxb = a[3];
                    int nam = Integer.parseInt(a[4]);
                    int sl = Integer.parseInt(a[5]);
                    double gia = Double.parseDouble(a[6]);

                    Sach s;

                    if (a[0].equals("SGK")) {
                        s = new SachGiaoKhoa(ma, ten, nxb,
                                nam, sl, gia, a[7]);

                    } else if (a[0].equals("STK")) {
                        double thue = Double.parseDouble(a[7]);

                        s = new SachThamKhao(ma, ten, nxb,
                                nam, sl, gia, thue);

                    } else {
                        throw new IllegalArgumentException("Loại sách không hợp lệ!");
                    }

                    if (timSach(ma) != null) {
                        throw new IllegalArgumentException("Mã sách bị trùng!");
                    }

                    dsSach.add(s);

                } catch (Exception e) {
                    System.out.println("Bỏ qua dòng dữ liệu lỗi: "
                            + dong + " - " + e.getMessage());
                }
            }

            System.out.println("Đọc file hoàn tất!");

        } catch (FileNotFoundException e) {
            System.out.println("Không tìm thấy file " + tenFile);
        } catch (IOException e) {
            System.out.println("Lỗi đọc file: " + e.getMessage());
        }
    }
}
