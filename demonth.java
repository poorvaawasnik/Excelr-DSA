//demon thread
class MyThread extends Thread{
    public void run(){
        while(true){
            System.out.println("hello all");
        }
    }
}
public class demonth {
    public static void main(String[] args) {
        System.out.println("main thread is started");
        MyThread m1=new MyThread();
        m1.setDaemon(true);
        m1.start();
        System.out.println("main is ended");
    }
    
}
