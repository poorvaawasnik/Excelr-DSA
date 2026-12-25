//string buffer and builder difference example


public class Demo7 {
    public static void main(String[] args) throws InterruptedException {
        StringBuilder sb=new StringBuilder();
        System.out.println(sb.length());
        Thread t1=new Thread(()->{
            for(int i=1;i<=1000;i++){
                sb.append("A");
            }
        });
        Thread t2=new Thread(()->{
            for(int i=1;i<=1000;i++){
                sb.append("A");
            }
        });
            t1.start();
            t2.start();
            t1.join();
            t2.join();
            System.out.println(sb.length());
        }
    }
    

