//abstract class
abstract class A{
     abstract void show();
    void display(){
       
        System.out.println("good afternoon");
    }
}
class B extends A{
    @Override
    void show(){
        System.out.println("hello all");
    }
}
public class abstraction {
    public static void main(String[] args){
        B b = new B();
        b.show();
        b.display();


    }

    
}
