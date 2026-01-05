package demostatic;


public class Test {
    public static void main(String[] args) {
        BookIT book = new BookIT("CODE");
        System.out.println(book.getName());
        System.out.println("Static "+BookIT.type);
        BookIT.show();
    }
}
