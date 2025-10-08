import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Scanner;

public class QuanLy {
    ArrayList<NhanVien> nhanVien;

    public QuanLy() {
        nhanVien = new ArrayList<>();
    }

    @SuppressWarnings("unchecked")
    public void LoadFromFile()
    { 
        try (
            FileInputStream fis = new FileInputStream("nhanvien.dat");
            ObjectInputStream ois = new ObjectInputStream(fis);
        )
        {
            nhanVien =  (ArrayList<NhanVien>) ois.readObject();
            System.out.println("Load thanh cong");
           
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void SaveToFile(String path)
    {
        try(FileOutputStream fos = new FileOutputStream(path);
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            )
        {
           oos.writeObject(nhanVien);
           System.out.println("Luu file thanh Cong!!!!!!!!!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void HienThiThongTin()
    {
        if (nhanVien.isEmpty()) {
            System.out.println("Danh Sach Rong");
        }
        else{
            for(NhanVien n : nhanVien)
            {
                System.out.println(n + "\n");
            }
        }
        SaveToFile("nhanvien.obj");
    }

    public void CopyTo(Scanner sc)
    {
        System.out.println("Nhap ten file :  ");
        String path = sc.nextLine();
        SaveToFile(path);
        
    }

    public void NhapThongTin(Scanner sc)
    {
        NhanVien nv = new NhanVien();
        nv.Nhap(sc);
        nhanVien.add(nv);
    }

    public void menu(Scanner sc)
    {
        while (true) {
            System.out.println("""
            =======menu======
            1.Nhap Thong Tin
            2.Doc du lieu tu file
            3.Ghi du lieu vao file
            4.Hien thong tin
            5.Copy file
            6.thoat
                """);

            System.out.println("Nhap lua chon :");
            int lc = sc.nextInt();
            sc.nextLine();
            switch (lc) {
                case 1:
                    NhapThongTin(sc);
                    break;
                case 2:
                    LoadFromFile();
                    break;
                case 3:
                    SaveToFile("nhanvien.dat");
                    break;
                case 4:
                    HienThiThongTin();
                    break;
                case 5:
                    CopyTo(sc);
                    break;
                case 6:
                    return;
            }
        }
    }
}