//if we have parameterized constructor is parent class then we must invoke manually
class A{
    A(String name){
        System.out.println("hello "+name);
    }
}class B extends A{
    B(){
        super("abcd");
        System.out.println("good afternoon");
    }
}
    public class parameterized {
        public static void main(String[] args) {
            B b = new B();
        }
    
}
