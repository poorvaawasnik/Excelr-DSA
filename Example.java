class A{
    A(String name){
        System.out.println("hello"+name);
    }
}
class B extends A{
    B(){
        super("abcd");
        System.out.println("good afternoon");
    }
    B(String name){
        this();
        System.out.println("good afternoon "+name);
    }
}
    public class Example {
    public static void main(String[] args) {
        B b = new B();
        B b2 = new B("pqr");
    }
}
