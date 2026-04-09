package main;
import main.services.AIEngineering;
import main.services.Devops;
import main.services.SystemDesign;
/*
class Alpha {
    public void disp()
    {
        System.out.println("Alpha");
    }

}
class Beta extends  Alpha{
    public void  beta()
    {
          Alpha object and call
        Alpha a = new Alpha(); // composition
        a.disp();
        disp(); // also in inheritance it get coupled.
    }
    }

*/
// Here alpha and beta are tighted coupled because if we make change in alpha then beta will also get impacted



public class LaunchApp {
    public static void main(String[] args) {
        Devops dev = new Devops(); // dependent object
        AIEngineering ai = new AIEngineering(); // dependent object
        SystemDesign sd = new SystemDesign(); // dependent
        Mybusiness b = new Mybusiness(); // target
        // DI ---> Injecting Dependent object into target object
        // setter injection
        b.setCourse(ai);
        boolean status = b.buyTheCourse(5000);
        if(status)
        {
            System.out.println("Successful");
        }
        else
        {
            System.out.println("Unsuccessful");
        }

    }

}
