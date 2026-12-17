//variables depends on interface
class A{
    int x = 10;
    void greet(){
        System.out.println("hello world");
    }
}
class B extends A{
    int x = 100;
    void greet(){
        System.out.println("hello everyone");
    }
}
public class variables {
    public static void main(String[] args) {
        A b = new B();
        b.greet();
        System.out.println(b.x);
    }
    
}
