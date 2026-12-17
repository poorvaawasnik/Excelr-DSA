//calling the parent method by super
class A{
    void greet(){
        System.out.println("hello all");
    }
}
class B extends A{
    void display(){
        super.greet();
        System.out.println("good afternoon");
    }
}

public class parentmethodsuper {
    public static void main(String[] args) {
        B b = new B();
        b.display();
        
    }
    
}
