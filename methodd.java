//if we r running the run method directly

class MyThread extends Thread{
    public MyThread(String string){
        super(string);
    }
    public void run(){
        System.out.println(Thread.currentThread().getName()+"execution started");
        System.out.println(Thread.currentThread().getName()+"execution ended");

    }
}
public class methodd {
    public static void main(String[] args) {
        MyThread m1=new MyThread("m1");

        m1.run();
    }
}
