package com.itvedant.flightmodeloop.models;

import java.util.Scanner;

public class Flight {
    // Instance variables
    String flightNumber, airlineName, source, destination;
    double price;

    // Zero-argument constructor
    Flight() {
    }

    // Parameterized constructor
    Flight(String flightNumber, String airlineName, String source,
            String destination, double price) {
        this.flightNumber = flightNumber;
        this.airlineName = airlineName;
        this.source = source;
        this.destination = destination;
        this.price = price;
    }

    void setFlightDetails(Scanner sc) {
        System.out.print("Enter flight number: ");
        flightNumber = sc.nextLine();
        System.out.print("Enter airline name: ");
        airlineName = sc.nextLine();
        System.out.print("Enter source: ");
        source = sc.nextLine();
        System.out.print("Enter destination: ");
        destination = sc.nextLine();
        System.out.print("Enter ticket price: ");
        price = Double.parseDouble(sc.nextLine());
    }

    void displayFlightDetails() {
        System.out.println(this);
    }

    @Override
    public String toString() {
        return "Flight: " + flightNumber + ", Airline: " + airlineName
                + ", " + source + " to " + destination + ", Price: " + price;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Flight f1 = new Flight();
        f1.setFlightDetails(sc);
        f1.displayFlightDetails();

        Flight f2 = new Flight("SR102", "SkyReserve Airways", "Delhi", "Goa", 5200);
        System.out.println(f2);
    }
}