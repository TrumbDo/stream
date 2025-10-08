
import java.util.Scanner;

public class NhanVien extends Person {
    private String phongBan;
    private float heSoLuong = 0.25f;
    private int luongCoBan = 10000000;
    private int thamNien;

    public NhanVien(String hoTen, String ngaySinh, String diaChi, String gioiTinh, String phongBan,int thamNien) {
        super(hoTen,ngaySinh,diaChi,gioiTinh);
        this.phongBan = phongBan;
        this.thamNien = thamNien;
    }
    
    public NhanVien(){}

    public String getPhongBan() {
        return phongBan;
    }

    public void setPhongBan(String phongBan) {
        this.phongBan = phongBan;
    }

    public int getThamNien() {
        return thamNien;
    }

    public void setThamNien(int thamNien) {
        this.thamNien = thamNien;
    }

    public double getLuongThucLinh() {
        return luongCoBan*heSoLuong*(1 + 1.0*thamNien/100);
    }

    @Override
    public void Nhap(Scanner sc) {
        super.Nhap(sc);
        System.out.println("Nhap Phong Ban");
        setPhongBan(sc.nextLine());
        System.out.println("Nhap Tham Nien");
        setThamNien(sc.nextInt());
        sc.nextLine();
    }

    @Override
    public String toString() {

        return "NhanVien [hoTen=" + getHoTen() + ", ngaySinh=" + getNgaySinh() + ", diaChi=" + getDiaChi() + ", gioiTinh=" + getGioiTinh() + ", phongBan=" + getPhongBan() + ", thamNien=" + getThamNien() + "]";
       
    }
    
}