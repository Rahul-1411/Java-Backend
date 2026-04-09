package main;
import main.services.Icourse;

public class Mybusiness {
    private Icourse course;

    public void setCourse(Icourse course) // Icourse course = new Devops();
     {
        this.course = course;
    }

    public boolean buyTheCourse(double amount)
    {
        //Devops dev = new Devops();
       // course.registerTheCourse(amount); // exception of NUll pointer
//      Boolean status =   course.registerTheCourse(amount);
//
//        return status;
        return course.registerTheCourse(amount);

    }
}
