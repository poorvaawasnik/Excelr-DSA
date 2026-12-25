 class Demo6 {
    static Object Lock1=new Object();
    static Object Lock2=new Object();
    public static void main(String[] args) {
        Thread t1=new Thread(()->{
            synchronized(Lock1){
                System.out.println("thread 1 holding the lock1");
                synchronized(Lock2){
                    System.out.println("thread 2 holding the lock2");
                }
            }
        });
        Thread t2=new Thread(()->{
            synchronized(Lock2){
                System.out.println("thread 2 holding the lock2");
                synchronized(Lock1){
                    System.out.println("thread 2 holding the lock1");
                }
                }
            });
            t1.start();
            t2.start();
        }
    }
