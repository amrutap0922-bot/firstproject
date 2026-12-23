package com.itvedant.firstproject;

import java.util.Scanner;

public class FlightBooking {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter passenger name: ");
        String name = sc.nextLine();
        System.out.print("Enter number of tickets: ");
        int tickets = sc.nextInt();
        System.out.print("Enter price per ticket: ");
        double price = sc.nextDouble();
        System.out.print("Do you want a meal? (true/false): ");
        boolean meal = sc.nextBoolean();

        double totalFare = tickets * price;
        double discount = (tickets >= 4) ? totalFare * 0.10 : 0;
        double finalAmount = totalFare - discount;
        finalAmount += 500; // service charge
        boolean specialOffer = tickets >= 2 && finalAmount > 10000;

        System.out.println("\n*** Booking Details ***");
        System.out.println("Passenger: " + name);
        System.out.println("From: Mumbai  To: Delhi");
        System.out.println("Total Fare: " + totalFare);
        System.out.println("Discount: " + discount);
        System.out.println("Service Charge: 500");
        System.out.println("Final Amount: " + finalAmount);
        System.out.println("Special Offer: " + (specialOffer ? "Yes" : "No"));
        System.out.println("Meal: " + (meal ? "Included" : "Not selected"));

        sc.close();
    }
}