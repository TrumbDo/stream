import java.io.BufferedReader;
import java.io.InputStreamReader;

public class test {
    public static void main(String[] args) {
        InputStreamReader read = new InputStreamReader(System.in);
        try {
            BufferedReader bw = new BufferedReader(read);
            System.out.println("nhap :");
            String s = bw.readLine();
            System.out.println(s);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
