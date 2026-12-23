class MyThread extends Thread{
    public MyThread(String string){
        super(string);
    }
    public void run(){
        for(int i = 1; i<=10;i++){
            System.out.println(Thread.currentThread().getName()+" "+i);
            if(i==5){
            try{
                Thread.sleep(5000);
            }catch(InterruptedException e){
                e.printStackTrace();
            }
        }
        }
        }
    }

    public class Ex3th {
    public static void main(String[] args) {
        MyThread t1=new MyThread("Mythread1");
        MyThread t2=new MyThread("Mythread2");
        t1.start();
        t2.start();
    }
}
