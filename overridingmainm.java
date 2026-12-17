//overriding of main method is not possible
class A{
    public static void main(String[] args) {
        System.out.println("good afternoon");
    }
}
class B extends A{
    public static void main(String[] args) {
        System.out.println("good evening");
    }
}
public class overridingmainm {
    public static void main(String[] args) {
        A a= new B();
        a.main(args);
    }
    
}
