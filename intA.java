/*interface A{
void show();
class Demo{
public static void main(String[] args){
A obj = new A(){
public void show(){
System.out.println("hello all");
}
};
obj.show();
}
}*/
public class intA {
    public static void main(String[] args) {
        Runnable m1=new Runnable() {
            @Override
            public void run(){
                System.out.println("hello");
            }
        };
        Thread t1=new Thread(m1);
        t1.start();
    }
}
