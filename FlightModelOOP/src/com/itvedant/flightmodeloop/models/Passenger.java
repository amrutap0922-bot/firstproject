package com.itvedant.flightmodeloop.models;

public class Passenger {
    private String name;
    private int age;
    private String passportNumber;

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getPassportNumber() {
        if (passportNumber == null) {
            return "Not set";
        }
        return "XXXX" + passportNumber.substring(4);
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        if (age > 0 && age <= 120) {
            this.age = age;
        } else {
            System.out.println("Error: Invalid age.");
        }
    }

    public void setPassportNumber(String passportNumber) {
        if (passportNumber != null && passportNumber.matches("[A-Z][0-9]{7}")) {
            this.passportNumber = passportNumber;
        } else {
            System.out.println("Error: Invalid passport number.");
        }
    }
}