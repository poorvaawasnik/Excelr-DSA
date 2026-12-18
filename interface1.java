interface Fly{
    void flyable();
    default void greet(){
        System.out.println("hello all");
    }
    static void display(){
        System.out.println("good morning");
    }
}
class Bird implements Fly{
    @Override
    public void flyable(){
        System.out.println("Bird is flying");
    }
}
class Aeroplane implements Fly{
    @Override
    public void flyable(){
        System.out.println("Aeroplane is flying");
    }
}
public class interface1 {
    public static void main(String[] args) {
        Aeroplane a = new Aeroplane();
        a.flyable();
        Bird b = new Bird();
        b.flyable();
        b.greet();
        Fly.display();
    }
    
}
