//implementing the runnable interface

class MyThread implements Runnable{
    public void run(){
        for(int i=1;i<=10;i++){
            System.out.println("this is "+Thread.currentThread().getName()+" i value "+i);
        }
    }
}
public class imprinter {
    public static void main(String[] args) {
        MyThread t = new MyThread();
        MyThread t2 = new MyThread();
        Thread m = new Thread(t);
        Thread m2 = new Thread(t2);
        m.start();
        m2.start();
    }
}
