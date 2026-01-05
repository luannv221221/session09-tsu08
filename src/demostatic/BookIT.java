package demostatic;

public class BookIT {
    static String type;
    private String name;

    static {
        type = "100";
    }
    public BookIT(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
    public void  demo(){

        System.out.println("no-static");
    }
    public static void show() {

        System.out.println("Xin chao thong tin");
    }
}
