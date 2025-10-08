import java.util.Scanner;

public class main {
    @SuppressWarnings("all")
    public static void main(String[] args) {
       QuanLy ql = new QuanLy();
       Scanner sc = new Scanner(System.in);
       ql.menu(sc);
       sc.close();
    }
}
