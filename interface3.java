interface Fly{
    void flyable();
    default void greet(){
        System.out.println("hello all");
    }
    static void display(){
        System.out.println("good morning");
    }
}
abstract class Bird implements Fly{}
class Bird2 extends Bird{
    @Override
    public void flyable(){
    System.out.println("bird2 followed the contract");
    }
}
public  class interface3{
    public static void main(String[] args) {
        Bird2 b2 = new Bird2();
        b2.flyable();
    }
}
