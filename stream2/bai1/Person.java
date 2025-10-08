import java.io.Serializable;
import java.util.Scanner;

public class Person implements Serializable{

    private String hoTen;
    private String ngaySinh;
    private String diaChi;
    private String gioiTinh;

    public Person(){}

    public Person(String hoTen, String ngaySinh, String diaChi, String gioiTinh) {
        this.hoTen = hoTen;
        this.ngaySinh = ngaySinh;
        this.diaChi = diaChi;
        this.gioiTinh = gioiTinh;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public String getNgaySinh() {
        return ngaySinh;
    }

    public void setNgaySinh(String ngaySinh) {
        this.ngaySinh = ngaySinh;
    }

    public String getDiaChi() {
        return diaChi;
    }

    public void setDiaChi(String diaChi) {
        this.diaChi = diaChi;
    }

    public String getGioiTinh() {
        return gioiTinh;
    }

    public void setGioiTinh(String gioiTinh) {
        this.gioiTinh = gioiTinh;
    }

    public void Nhap(Scanner sc)
    {
        System.out.println("Nhap Ho Ten");
        setHoTen(sc.nextLine());
        System.out.println("Nhap Ngay Sinh");
        setNgaySinh(sc.nextLine());
        System.out.println("Nhap Dia Chi");
        setDiaChi(sc.nextLine());
        System.out.println("nhap Gioi Tinh");
        setGioiTinh(sc.nextLine());
    }
}