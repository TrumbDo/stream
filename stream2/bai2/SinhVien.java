import java.io.Serializable;
import java.util.Scanner;

public class SinhVien implements Serializable{
    private String maSinhVien;
    private String hoTen;
    private String gioiTinh;
    private String diemTrungBinh;

    public SinhVien() {}

    public SinhVien(String maSinhVien, String hoTen, String gioiTinh, String diemTrungBinh) {
        this.maSinhVien = maSinhVien;
        this.hoTen = hoTen;
        this.gioiTinh = gioiTinh;
        this.diemTrungBinh = diemTrungBinh;
    }

    public String getMaSinhVien() {
        return maSinhVien;
    }

    public void setMaSinhVien(String maSinhVien) {
        this.maSinhVien = maSinhVien;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public String getGioiTinh() {
        return gioiTinh;
    }

    public void setGioiTinh(String gioiTinh) {
        this.gioiTinh = gioiTinh;
    }

    public String getDiemTrungBinh() {
        return diemTrungBinh;
    }

    public void setDiemTrungBinh(String diemTrungBinh) {
        this.diemTrungBinh = diemTrungBinh;
    }
    
    public void nhapThongTin(Scanner sc) {
        System.out.print("Nhap ma SV: ");
        setMaSinhVien(sc.nextLine());
        System.out.print("Nhap ho ten: ");
        setHoTen(sc.nextLine());
        System.out.print("Nhap gioi tinh: ");
        setGioiTinh(sc.nextLine());
        System.out.print("Nhap diem TB: ");
        setDiemTrungBinh(sc.nextLine());
    }

    @Override
    public String toString() {
       return getMaSinhVien() + "|" + getHoTen() + "|" + getGioiTinh() + "|" + getDiemTrungBinh(); 
    }

}
