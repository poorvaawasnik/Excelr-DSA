//single inheritance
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
public class sininher {
    public static void main(String[] args) {
        B b = new B();
        b.greet();
        b.display();;
    }

}
