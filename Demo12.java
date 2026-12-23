public class Demo12 {
    public static void main(String[] args) {
        Runnable m1=() ->System.out.println("hello");
        Thread t1=new Thread(m1);
        t1.start();
    }
}
