package com.itvedant.firstproject;

import java.util.Scanner;

public class ValidBooking {
    static String name, category;
    static int tickets;
    static double price, totalFare, discount, finalAmount;
    static boolean bookingStatus;

    static void setBookingDetails() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter passenger name: ");
        name = sc.nextLine();
        System.out.print("Enter number of passengers (1-5): ");
        tickets = sc.nextInt();

        if (tickets > 0 && tickets <= 5) {
            System.out.print("Enter price per ticket: ");
            price = sc.nextDouble();
            sc.nextLine(); // clears the leftover Enter
            System.out.print("Enter category (regular/student/armed forces): ");
            category = sc.nextLine().trim().toLowerCase();
            bookingStatus = true;

            switch (category) {
                case "regular":
                    calculateFare(0);
                    break;
                case "student":
                    calculateFare(0.10);
                    break;
                case "armed forces":
                    calculateFare(0.15);
                    break;
                default:
                    System.out.println("Error: Invalid category.");
                    bookingStatus = false;
            }
        } else {
            System.out.println("Error: Passengers must be between 1 and 5.");
            bookingStatus = false;
        }
    }

    static void calculateFare(double rate) {
        totalFare = tickets * price;
        discount = totalFare * rate;
        finalAmount = totalFare - discount + 500; // service charge
    }

    static void displayBookingDetails() {
        System.out.println("\n*** Booking Details ***");
        System.out.println("Passenger: " + name);
        System.out.println("Passengers: " + tickets);
        System.out.println("Category: " + category);
        System.out.println("Total Fare: " + totalFare);
        System.out.println("Discount: " + discount);
        System.out.println("Final Amount: " + finalAmount);
    }

    public static void main(String[] args) {
        setBookingDetails();
        if (bookingStatus) {
            displayBookingDetails();
        }
    }
}