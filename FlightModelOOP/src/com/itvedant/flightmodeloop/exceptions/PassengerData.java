package com.itvedant.flightmodeloop.exceptions;

import java.util.Scanner;

public class PassengerData {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Passenger p = new Passenger();

        System.out.print("Enter name: ");
        p.name = sc.nextLine();

        while (p.age <= 0) {
            System.out.print("Enter age: ");
            try {
                p.age = Integer.parseInt(sc.nextLine());
                if (p.age <= 0) {
                    System.out.println("Age must be more than 0.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid age. Please enter a number.");
            }
        }

        System.out.print("Enter passport number: ");
        try {
            p.setPassportNumber(sc.nextLine());
            System.out.println(p);
        } catch (InvalidPassportNumber e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            System.out.println("Booking process finished.");
        }
    }
}
