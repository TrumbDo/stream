import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Scanner;

public class QuanLy {
    ArrayList<Books> books;
    public QuanLy() {
        books = new ArrayList<>();
    }

    public void saveFile()
    {
        try (FileOutputStream fos = new FileOutputStream("books.dat");
             ObjectOutputStream oos = new ObjectOutputStream(fos);)
            {
            oos.writeObject(books);
            System.out.println("Luu thanh cong!!!!!!");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    @SuppressWarnings("all")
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
        
        try(FileInputStream fis = new FileInputStream(sourcefile.getAbsolutePath());
            ObjectInputStream ois = new ObjectInputStream(fis);

            FileOutputStream fos = new FileOutputStream(backupfile.getAbsolutePath());
            ObjectOutputStream oos = new ObjectOutputStream(fos);) 
        {
            ArrayList<Books> Buffer = (ArrayList<Books>) ois.readObject();
            oos.writeObject(Buffer);
            System.out.println("Backup thanh cong vao :" + backupfile.getAbsolutePath());
        } catch (Exception e) {
           e.printStackTrace();
        }
        if(sourcefile.delete()) 
        {
            System.out.println("xoa file thanh cong file source");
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
