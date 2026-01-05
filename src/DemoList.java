import java.util.ArrayList;
import java.util.List;

public class DemoList {
    public static void main(String[] args) {
        List<Cat> cats = new ArrayList<>();

        Cat cat1 = new Cat("Tom",10,"Doi","Anh");
        Cat cat2 = new Cat("Tom2",10,"Doi","Anh");
        Cat cat3 = new Cat("Tom3",10,"Doi","Anh");

        cats.add(cat1);
        cats.add(cat2);
        cats.add(cat3);
        cats.remove(cat1);
        for (Cat cat : cats) {
            if(cat.getName().equals("Tom3")){
               cat.setName("Tom Update");
               cat.setAge(30);
               cat.setColor("gUGUGUG");
            }
        }
        cat3.eat();
    }
}
