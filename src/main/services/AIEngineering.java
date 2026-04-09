package main.services;

public class AIEngineering implements  Icourse {

    @Override
    public boolean registerTheCourse(double amount) {
        System.out.println("Registered in AI engineering course and fees paid is "+amount);
        return  true;
    }
}
