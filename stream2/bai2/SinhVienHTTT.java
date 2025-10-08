import java.util.Scanner;

public class SinhVienHTTT extends SinhVien  {
    private String hocPhi;

    public SinhVienHTTT(){}

    public SinhVienHTTT(String maSinhVien, String hoTen, String gioiTinh, String diemTrungBinh, String hocPhi) {
        super(maSinhVien, hoTen, gioiTinh, diemTrungBinh);
        this.hocPhi = hocPhi;
    }
    
    public String getHocPhi() {
        return hocPhi;
    }

    public void setHocPhi(String hocPhi) {
        this.hocPhi = hocPhi;
    }

    @Override
    public void nhapThongTin(Scanner sc) {
        super.nhapThongTin(sc);
        System.out.println("Nhap Hoc Phi :");
        setHocPhi(sc.nextLine());
    }

    @Override
    public String toString() {
        return super.toString() + "|" + getHocPhi();
    }
}
