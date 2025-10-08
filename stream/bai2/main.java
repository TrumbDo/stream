import java.util.Scanner;
@SuppressWarnings("all")
public class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        QuanLySinhVien ql = new QuanLySinhVien();
        ql.menu(sc);
        sc.close();
    }
}
