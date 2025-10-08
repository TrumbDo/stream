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
    public String toString() {
        return getHoTen() + "$" + getNgaySinh() + "$" + getDiaChi() + "$" + getGioiTinh() + "$" + getPhongBan() + "$" + getThamNien();
    }
}