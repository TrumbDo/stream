import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class QuanLy {
    ArrayList<Books> books;
    public QuanLy() {
        books = new ArrayList<>();
    }

    public void saveFile()
    {
        File f = new File("books.dat");
        try (
            FileWriter fw = new FileWriter(f);
            BufferedWriter bw = new BufferedWriter(fw);)
            {
           
            for (Books b : books) {
                bw.write(b.toString());
                bw.newLine();
            }
            System.out.println("Luu thanh cong!!!!!!");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void backUpAndDelete(Scanner sc)
    {
        System.out.println("Nhap duong dan :");
        String dirPath = sc.nextLine().trim();

        System.out.println("Nhap ten file back up :");
        String fileName = sc.nextLine();
        
        File dir = new File(dirPath);
        if(!dir.exists())
        {
            dir.mkdirs();
        }

        File sourcefile = new File("books.dat");
        if(!sourcefile.exists()){
            System.out.println("source file khong ton tai");
            return;
        }

        File backupfile = new File(dir,fileName);
        
        try ( 
            FileReader fd = new FileReader(sourcefile);
            BufferedReader bd = new BufferedReader(fd);

            FileWriter fw = new FileWriter(backupfile);
            BufferedWriter bw = new BufferedWriter(fw)
            )
            
            {
            
            System.out.println("Da tao file backup!!!!!");

            String line;

            while(true)
            {
                line = bd.readLine();
                if(line == null) break;
                bw.write(line);
                bw.newLine();
            }
            bw.flush();
            bw.close();
            System.out.println("backup thanh cong");
         
        } catch (IOException e) {
           e.printStackTrace();
        }
        if(sourcefile.delete()) 
        {
            System.out.println("xoa file thanh cong");
        }
        
    }

    public void NhapThongTin(Scanner sc){
        Books b = new Books();
        b.Nhap(sc);
        books.add(b);
       
    }

    public void HienThiThongTin()
    {
        for (Books b : books) {
           System.out.println(b.toString());
        }
    }

    public void menu(Scanner sc)
    {
       while (true) {
            System.out.println("Nhap lua chon : ");
            System.out.println("""
                    1.Nhap thong tin
                    2.Hien thi thong tin
                    3.Luu file
                    4.Xoa file va backup du lieu
                    5.Thoat chuong trinh
                    """);
            int choose = sc.nextInt();
            sc.nextLine();
            switch (choose) {
                case 1:
                    NhapThongTin(sc);
                    break;
                case 2:
                    HienThiThongTin();
                    break;
                case 3:
                    saveFile();
                    break;
                case 4:
                    backUpAndDelete(sc);
                    break;
                case 5:
                   return;
            }
            
       } 
    }
}
