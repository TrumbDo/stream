import java.util.Scanner;
@SuppressWarnings("all")
public class main {
    public static void main(String[] args) {
        QuanLy ql = new QuanLy();
        Scanner sc = new Scanner(System.in);
        ql.menu(sc);
        sc.close();
    }
}
