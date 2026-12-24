package com.itvedant.flightmodeloop.models;

public class PassengerDemo {
    public static void main(String[] args) {
        Passenger p = new Passenger();
        p.setName("Amruta");
        p.setAge(-5);
        p.setAge(22);
        p.setPassportNumber("123");
        p.setPassportNumber("P1234567");

        System.out.println("Name: " + p.getName());
        System.out.println("Age: " + p.getAge());
        System.out.println("Passport: " + p.getPassportNumber());
    }
}