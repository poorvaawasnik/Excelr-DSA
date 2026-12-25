public class Demo123 {
   public static void main(String[] args) {
    Thread t1=new Thread(()->System.out.println("task done"));
    t1.start(); 
   } 
}
