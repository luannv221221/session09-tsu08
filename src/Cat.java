public class Cat {
    private  String name;
    private  int age;
    private   String color;
    private  String typeCat;

    public Cat() {
    }

    public Cat(String name, int age, String color, String typeCat) {
        this.name = name;
        this.age = age;
        this.color = color;
        this.typeCat = typeCat;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getTypeCat() {
        return typeCat;
    }

    public void setTypeCat(String typeCat) {
        this.typeCat = typeCat;
    }
    public void eat(){
        System.out.println("Toi laf "+this.name  + "Toi dang an");
    }
    public void run(){
        System.out.println("Toi dang chay");
    }

    @Override
    public String toString() {
        return "Cat{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", color='" + color + '\'' +
                ", typeCat='" + typeCat + '\'' +
                '}';
    }
}
