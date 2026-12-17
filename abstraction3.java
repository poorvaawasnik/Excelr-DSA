abstract class A{
    public abstract void show();
    public abstract void display();
}
class B extends A{
    @Override
    public void show(){
        System.out.println("hello all");
    }
    @Override
    public void display(){
        System.out.println("good afternoon");
    }
}
    public class abstraction3 {
        public static void main(String[] args) {
            B c = new B();
            c.show();
            c.display();
        }
    
}
//public>protected>default>private
