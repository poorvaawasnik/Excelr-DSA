class A{
    void show(){
        System.out.println("hello all");
    }}
    class B extends A{
        void show(){
            System.out.println("hello everyone");
        }
    }
        public class Moverriding {
            public static void main(String[] args) {
                B b = new B();
                b.show();
            }
    
}
