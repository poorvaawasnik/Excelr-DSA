//Thread.sleep()
 class myThread extends Thread{
    public void run(){
        System.out.println("thread is started");
        try{
            Thread.sleep(3000);
        }catch(InterruptedException e){
            System.out.println("exceptions got here....");
        }
        System.out.println("Thread is ended");
    }
}
public class Threslee{
    public static void main(String[] args) {
        myThread m =new myThread();
        m.start();
    }
}
