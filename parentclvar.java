//to refer parent class var

class A{
    int x = 10;
}
class B extends A{
    int x = 100;
    void show(){
        System.out.println(super.x);
    }
}
public class parentclvar {
    public static void main(String[] args) {
        B b = new B();
        b.show();
    }
    
}
