class A{
    void show(){
        System.out.println("hello all");
    }
    void display(){
        System.out.println("good afternoon");
    }

}
class B extends A{
    void show(){
        System.out.println("hello everyone");
    }
    void greet(){
        System.out.println("good morning");
    }
}
public class updown{
    public static void main(String[] args) {
        A b = new B();//upcasting
        b.show();
        b.display();
        B b2 = (B) b;//downcasting
        b2.show();
        b2.greet();
        b2.display();
    }
}