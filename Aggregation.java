//Aggregation (Weak HAS-A) 
class Student{
    String sname;
    public Student(String name){
        this.sname = sname;
    }
}
class College{
    Student s;
    String cname;
    public College(Student s, String cname){
        this.s = s;
        this.cname = cname;
    }
    void show(){
        System.out.println("Student name "+s.sname+" he is from "+cname);
    }
}
public class Aggregation {
    public static void main(String[] args) {
        Student s1 = new Student("xyz");
        College c1 = new College(s1, "abcd clg");
        c1.show();
    }
   


    
}