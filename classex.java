/*anonymous class extending a class

class Vehicle{
void start(){
System.out.println("vehicle started");
}}
class Car extends Vehicle{
public static void main(String[] args){
Car c = new Car();
c.start();
}}
*/

class Vehicle{
    void start(){
        System.out.println("vehicle started");
    }
}
public class classex {
    public static void main(String[] args) {
        Vehicle v=new Vehicle(){
            void start(){

            
            System.out.println("bike started");
            }
        };
        v.start();
    }
    
}
