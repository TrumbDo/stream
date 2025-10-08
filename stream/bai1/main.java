import java.util.Scanner;
@SuppressWarnings("all")
public class main {
    public static void main(String[] args) {
        QuanLy ql = new QuanLy();
        ql.LoadFromFile();
        ql.HienThiThongTin();
        Scanner sc = new Scanner(System.in);
        ql.CopyTo(sc);;
        sc.close();
    }
}
