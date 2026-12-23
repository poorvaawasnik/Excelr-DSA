//join()

class MyClass extends Thread{
    public MyClass(String string){
        super(string);
    }
    public void run(){
        System.out.println(Thread.currentThread().getName()+"execution started");
        for(int i=1;i<=10;i++){
            System.out.println(Thread.currentThread().getName()+" "+i);

        }
        System.out.println(Thread.currentThread().getName()+"execution ended");
    }
}
public class jointh {
    public static void main(String[] args) {
        System.out.println("main thread is started");
        MyClass m1=new MyClass("m1");
        m1.start();
        try{
            //m1.join();
            Thread.sleep(5000);
        }catch(InterruptedException e){
            e.printStackTrace();
        }
        for(int i = 1;i<=10;i++){
            System.out.println(Thread.currentThread().getName()+" "+i);

        }
        System.out.println("main is ended");
    }
}
