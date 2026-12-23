package com.itvedant.firstproject;

import java.util.Scanner;

public class BookingOperations {
    // Static variables
    static String name;
    static int tickets;
    static double price;
    static double totalFare, discount, finalAmount;

    // Task 1: accept input
    static void setBookingDetails() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter passenger name: ");
        name = sc.nextLine();
        System.out.print("Enter number of tickets: ");
        tickets = sc.nextInt();
        System.out.print("Enter price per ticket: ");
        price = sc.nextDouble();
    }

    // Task 2: calculate fare
    static void calculateFare() {
        totalFare = tickets * price;
        discount = (tickets >= 4) ? totalFare * 0.10 : 0;
        finalAmount = totalFare - discount;
        finalAmount += 500; // service charge
    }

    // Task 3: display details
    static void displayBookingDetails() {
        System.out.println("\n*** Booking Details ***");
        System.out.println("Passenger: " + name);
        System.out.println("Tickets: " + tickets);
        System.out.println("Total Fare: " + totalFare);
        System.out.println("Discount: " + discount);
        System.out.println("Final Amount: " + finalAmount);
    }

    public static void main(String[] args) {
        setBookingDetails();
        calculateFare();
        displayBookingDetails();
    }
}