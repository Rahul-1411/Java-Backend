package main.services;

public class Devops implements  Icourse {

    @Override
    public boolean registerTheCourse(double amount) {
        System.out.println("Registred in Devops course and fees paid is "+amount);
        return true;
    }
}
