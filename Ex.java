public class Ex {
     static void greet()
     {
        System.out.println("hello all");
        greet();
    }
    public static void main(String[] args) {
        greet();
    }
}
