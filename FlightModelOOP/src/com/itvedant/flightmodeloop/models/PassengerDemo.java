package com.itvedant.flightmodeloop.models;

public class PassengerDemo {
    public static void main(String[] args) {
        Passenger p = new Passenger();
        p.setName("  amruta   SHARMA ");
        p.setAge(22);
        p.setPassportNumber("123");
        p.setPassportNumber("p1234567");

        System.out.println("Name: " + p.getName());
        System.out.println("Age: " + p.getAge());
        System.out.println("Passport: " + p.getMaskedPassport());
    }
}