//multiple inheritance by java
interface A{
    void show();
}
interface B{
    void display();
}
class C implements A,B{
    @Override
    public void display(){
        System.out.println("hello all");
    }
    @Override
    public void show(){
        System.out.println("good afternoon");
    }
}

public class mulinrinter {
    C c = new C();
    c.display();
    c.show();

}
