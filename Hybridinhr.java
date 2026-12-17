//HYbrid inheritance
class A{
    void greet(){
        System.out.println("hello all");
    }
}
class B extends A{
    void display(){
        System.out.println("good afternoon");
    }
}
class C extends A{
    void show(){
        System.out.println("good morning");
    }
}
class D extends C{
    void prnt(){
        System.out.println("good evening");
    }
}
public class Hybridinhr {
    public static void main(String[] args) {
    D d = new D();
    d.show();
    d.greet();
    d.prnt();
}
    
}
