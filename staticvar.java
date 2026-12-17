//static var and methods we cannot override
class A{
    static int x = 10;
    static void greet(){
        System.out.println("hello world");
    }
}
class B extends A{
    static int x = 100;
    static void greet(){
        System.out.println("hello everyone");
    }
}
public class staticvar {
    public static void main(String[] args) {
        A b = new B();
        b.greet();
        System.out.println(b.x);
    }
    
}
