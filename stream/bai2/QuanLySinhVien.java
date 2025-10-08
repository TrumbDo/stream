import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class QuanLySinhVien {
    ArrayList<SinhVienHTTT> HTTT;
    ArrayList<SinhVienUTT> UTT;

    public QuanLySinhVien() {
        HTTT = new ArrayList<>();
        UTT = new ArrayList<>();
    }

    public void luuHTTT()
    {
        try {
            File f = new File( "svhttt.dat");
            FileWriter fw = new FileWriter(f);
            BufferedWriter bw = new BufferedWriter(fw);
            for(SinhVienHTTT s : HTTT){
                bw.write(s.toString());
                bw.newLine();
            }

            bw.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void luuUTT()
    {
        try {
            File f = new File("svutt.dat");
            FileWriter fw = new FileWriter(f);
            BufferedWriter bw = new BufferedWriter(fw);
            for(SinhVienUTT s : UTT){
                bw.write(s.toString());
                bw.newLine();
            }

            bw.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void luuFile()
    {
        luuHTTT();
        luuUTT();
    }

    public void menu(Scanner sc)
    {
        Boolean loop = true;
        while(loop)
        {
            System.out.println("""
                ====Quan ly Sinh Vien ====
                1.Nhap thong tin sinh vien HTTT
                2.Nhap thong tin sinh vie UTT
                3.Luu file 
                4.In danh sach sinh vien HTTT
                5.In danh sach sinh vien UTT
                6.thoat khoi chuong chinh 
                    """);
                int luaChon = sc.nextInt();
                sc.nextLine();
                switch (luaChon) {
                    case 1:
                        SinhVienHTTT svhttt = new SinhVienHTTT();
                        svhttt.nhapThongTin(sc);
                        HTTT.add(svhttt);
                        break;
                    case 2:
                        SinhVienUTT svutt = new SinhVienUTT();
                        svutt.nhapThongTin(sc);
                        UTT.add(svutt);
                        break;
                    case 3:
                        luuFile();
                        break;
                    case 4:
                        for (SinhVienHTTT s : HTTT) {
                            System.out.println(s + "\n");
                        }
                        break;
                    case 5:
                        for (SinhVienUTT s : UTT) {
                            System.out.println(s + "\n");
                        }
                        break;
                    case 6:
                        loop = false;
                        break;
                    default:
                        System.out.println("Lua chon khong hop le, vui long thu lai!");
                        break;
                }
        }
    }
}
