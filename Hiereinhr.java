//Hierarchial inheritance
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
public class Hiereinhr {
    public static void main(String[] args) {
        C c = new C();
        c.greet();
        c.show();
        B b = new B();
        b.greet();
        b.display();
    }
}
