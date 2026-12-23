/*Thread implement using lambda 

interface A{
void show();
}
class Test implements A{
@Override
public void show(){
System.out.println("hello all");
}}
public class Ex{
public static void main(String[] args){
Test obj=new Test();
obj.show();
}}
*/
class MyThread implements Runnable{
    @Override
    public void run(){
        System.out.println("hello");
    }
}
class Ex3ano {
    public static void main(String[] args) {
        MyThread m1=new MyThread();
        Thread t = new Thread(m1);
        t.start();
    }
}
