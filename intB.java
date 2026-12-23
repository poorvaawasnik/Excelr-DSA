interface A {
    void show();
}

public class intB {
    public static void main(String[] args) {

        A obj = () -> System.out.println("hello");

        obj.show();
    }
}