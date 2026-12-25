//threadpool

class Task implements Runnable{
    String s;
    Task(String s){
        this.s=s;
    }
    @Override
    public void run(){
        System.out.println(Thread.currentThread().getName()+" is started work"+s);
        try{
            Thread.sleep(2000);
        }catch(InterruptedException e){
            e.printStackTrace();
        }
        System.out.println(Thread.currentThread().getName()+" is completed work "+s);
    }
}
public class threadpoo {
    public static void main(String[] args) {
        ExecutorService execute=Executors.newFixedThreadPool(5);
        for(int i=1;i<=15;i++){
            Runnable task=new Task(" "+i);
            execute.execute(task);

        }
    }
    
}
