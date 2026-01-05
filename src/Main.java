import demostatic.BookIT;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        // tao doi tuong meo tom
        Cat tom = new Cat();
        Cat bob = new Cat("Bob", 25, "red", "Meo Anh");

        // truy cap vao thuoc tinh or phuong thuc
        tom.setName("Tom");
        tom.setAge(25);
        tom.setColor("blue");
        tom.setTypeCat("Hoat Hinh");

        tom.eat();
        bob.eat();
        System.out.println("Name Doi tuong bob : " + bob.getName());

        BookIT.show();
    }
}