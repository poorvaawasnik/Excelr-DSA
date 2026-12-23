//handling the interrupted exception

class MyThread extends Thread{
    public MyThread(String string){
        super(string);
    }
    public void run(){
        System.out.println(Thread.currentThread().getName()+"execution started");
        try{
            Thread.sleep(5000);
        }catch(InterruptedException e){
            System.out.println("exception handled");
        }
        System.out.println(Thread.currentThread().getName()+"execution ended");

    }
}
public class Ex5th {
    public static void main(String[] args) {
        MyThread m1=new MyThread("MyThread1");
        m1.start();
        m1.interrupt();
    }
}
