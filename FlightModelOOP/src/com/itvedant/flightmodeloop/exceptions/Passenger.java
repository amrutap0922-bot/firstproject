package com.itvedant.flightmodeloop.exceptions;

public class Passenger {
    String name;
    int age;
    private String passportNumber;

    void setPassportNumber(String passportNumber) throws InvalidPassportNumber {
        if (passportNumber.length() != 7) {
            throw new InvalidPassportNumber("Passport number must have 7 characters.");
        }
        this.passportNumber = passportNumber;
    }

    @Override
    public String toString() {
        return "Name: " + name + ", Age: " + age + ", Passport: " + passportNumber;
    }
}