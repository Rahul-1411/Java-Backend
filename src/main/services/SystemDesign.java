package main.services;

public class SystemDesign implements  Icourse {


    @Override
    public boolean registerTheCourse(double amount) {
        System.out.println("Registered in System Design course and fees paid is "+amount);
       return  true;
    }
}
