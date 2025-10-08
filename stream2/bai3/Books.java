import java.io.Serializable;
import java.util.Scanner;

public class Books implements Serializable {
    private String id;
    private String authors;
    private String title;
    private String category;

   public static final String TAP_CHI = "tap chi";
    public static final String KHXH = "khxh";
    public static final String KHTN = "khtn";
    public static final String LUAN_VAN = "luan van";

    public Books(String id, String authors, String title, String category) {
    this.id = id;
    this.authors = authors;
    this.title = title;
    setCategory(category);
    }

    public Books(){};

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getAuthors() {
        return authors;
    }

    public void setAuthors(String authors) {
        this.authors = authors;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        String cat = category.trim().toLowerCase();
         if (cat.equals(TAP_CHI) || cat.equals(KHXH)
            || cat.equals(KHTN) || cat.equals(LUAN_VAN)) {
            this.category = cat;
        } else {
            throw new IllegalArgumentException("Category không hợp lệ! Chỉ nhận: "
                    + "TAP CHI" + ", " + "KHXH" + ", " + "KHTN" + ", " + "LUAN_VAN");
        }
    }   

    public void Nhap(Scanner sc)
    {
        System.out.println("Nhap id : ");
        setId(sc.nextLine());
        System.out.println("Nhap ten tac gia : ");
        setAuthors(sc.nextLine());
        System.out.println("Nhap tieu de : ");
        setTitle(sc.nextLine());
        System.out.println("Nhap the loai : ");
        setCategory(sc.nextLine());
    }

    @Override   
    public String toString() {
        return "Books [id=" + id + ", authors=" + authors + ", title=" + title + ", category=" + category + "]";
    }
}
