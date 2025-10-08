import java.util.Scanner;

public class SinhVienUTT extends SinhVien {
    public String donVi;
    public String luong;

    public SinhVienUTT() {}

    public SinhVienUTT(String maSinhVien, String hoTen, String gioiTinh, String diemTrungBinh, String donVi,
            String luong) {
        super(maSinhVien, hoTen, gioiTinh, diemTrungBinh);
        this.donVi = donVi;
        this.luong = luong;
    }

    public String getDonVi() {
        return donVi;
    }

    public void setDonVi(String donVi) {
        this.donVi = donVi;
    }

    public String getLuong() {
        return luong;
    }

    public void setLuong(String luong) {
        this.luong = luong;
    }

    @Override
    public void nhapThongTin(Scanner sc) {
        super.nhapThongTin(sc);
        System.out.println("Nhap don vi :");
        setDonVi(sc.nextLine());
        System.out.println("Nhap luong :");
        setLuong(sc.nextLine());
    }

    @Override
    public String toString() {
        return super.toString() + "|" + getDonVi() + "|" + getLuong();
    }
}