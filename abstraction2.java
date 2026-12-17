abstract class A{
    abstract void show();
    abstract void display();
    }
    abstract class B extends A{}
        class C extends B{
         @Override
         void show(){
            System.out.println("hello all");
         } 
         @Override
         void display(){
            System.out.println("good afternoon");
         }  
     }
    
    public class abstraction2 {
        public static void main(String[] args) {
            C c = new C();
            c.show();
            c.display();
        }
    
    }

