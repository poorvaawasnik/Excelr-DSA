//Multi threading

//1.Extending the thread class

class MyThread extends Thread{
    public MyThread(String string){
        super(string);
    }
    public void run(){
        for(int i=1;i<=10;i++){
            System.out.println("this is"+Thread.currentThread().getName()+" i value "+i);
        }

    }
}

public class multith {
    public static void main(String[] args) {
        MyThread t1=new MyThread("t1");
        MyThread t2=new MyThread("t2");
        t1.start();
        t2.start();
    }
}
