package com.itvedant.flightmodeloop.models;

public class Passenger {
    private String name;
    private int age;
    private String passportNumber;

    // "  amruta   SHARMA " becomes "Amruta Sharma"
    private String formatName(String name) {
        if (name == null || name.trim().isEmpty()) {
            return "Unknown";
        }
        StringBuilder result = new StringBuilder();
        for (String word : name.trim().toLowerCase().split("\\s+")) {
            result.append(Character.toUpperCase(word.charAt(0)))
                  .append(word.substring(1))
                  .append(" ");
        }
        return result.toString().trim();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = formatName(name);
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age > 0 && age <= 120) {
            this.age = age;
        } else {
            System.out.println("Error: Invalid age.");
        }
    }

    public void setPassportNumber(String passportNumber) {
        if (passportNumber != null
                && passportNumber.trim().toUpperCase().matches("[A-Z][0-9]{7}")) {
            this.passportNumber = passportNumber.trim().toUpperCase();
        } else {
            System.out.println("Error: Invalid passport number.");
        }
    }

    public String getMaskedPassport() {
        if (passportNumber == null) {
            return "Not set";
        }
        return "XXXX" + passportNumber.substring(4);
    }
}