package week1;
class Student
{
    int id;
    String name;
    double age;
    void sleep()
    {
        System.out.println("Student is sleeping");

    }
    void study()
    {
        System.out.println("Student must study");
    }



}


public class blueprint {
    public static void main(String[] args) {
        Student stu = new Student();
        stu.sleep();
        stu.study();
    }
}
