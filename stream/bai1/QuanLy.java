import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class QuanLy {
    ArrayList<NhanVien> nhanVien;

    public QuanLy() {
        nhanVien = new ArrayList<>();
    }

    public void LoadFromFile()
    { 
        try {
            File f = new File("nhanvien.dat");
            FileReader fr = new FileReader(f);
            BufferedReader br = new BufferedReader(fr);
            
            while (true) {
                String line = br.readLine();
                if (line == null ) break;
                String[] info = line.split("\\$");
                if(info.length == 6)
                {
                    nhanVien.add(new NhanVien(info[0], info[1], info[2], info[3], info[4],Integer.parseInt(info[5])));
                }
                else
                {
                    System.out.println("du lieu khong hop le");
                }
            }
            System.out.println("Load thanh cong");
            br.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void SaveToFile(String path)
    {
        File f = new File(path);
        try( 
            FileWriter fr = new FileWriter(f);
            BufferedWriter br = new BufferedWriter(fr);) 
        {
            for(NhanVien nv :  nhanVien)
            {
                br.write(nv.toString());
                br.newLine();
            }
        } catch (IOException e) {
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
        SaveToFile("nhanvien.txt");
    }

    public void CopyTo(Scanner sc)
    {
        System.out.println("Nhap ten file :  ");
        String path = sc.nextLine();
        SaveToFile(path);
        
    }
}