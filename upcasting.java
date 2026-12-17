class A{
    void greet(){
        System.out.println("hello world");
    }
    void display(){
        System.out.println("good morning");
    }
}
class B extends A{
    void greet(){
        System.out.println("hello everyone");
    }
    void display(){
        System.out.println("good afternoon");
    }
}

         class C extends B{
            void greet(){
                System.out.println("hello all");
            }
            void display(){
                System.out.println("good morning");
            }
    
}
public class upcasting{
    public static void main(String[] args) {
        A a;
        a = new A();
        a.greet();
        a = new C();
        a.greet();;
    }
}

