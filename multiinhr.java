//Multi level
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
class C extends B{
    void show(){
        System.out.println("rest of code");
    }
}
public class multiinhr {
    public static void main(String[] args) {
        C c = new C();
        
        c.greet();
        c.display();
        c.show();
    }
}
