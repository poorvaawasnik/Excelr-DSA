//to call parent class constructor here it was invoked without writing any super() because java will add super()
class A{
    A(){
        System.out.println("hello all");
    }
}
class B extends A{
    B(){
        System.out.println("good afternonn");
    }
}
    public class parentclconc {
    public static void main(String[] args) {
        B b = new B();
    }
}
