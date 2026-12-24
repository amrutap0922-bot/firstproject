package com.itvedant.flightmodeloop.polymorphism;

public class Flight {
    double price;

    Flight(double price) {
        this.price = price;
        System.out.println("Flight constructor");
    }

    double calculateFare() {
        return price;
    }

    // Overloading: same name, different parameter
    double calculateFare(double discountPercent) {
        return calculateFare() - calculateFare() * discountPercent / 100;
    }

    public static void main(String[] args) {
        Flight f = new Flight(4500);
        System.out.println("Fare: " + f.calculateFare());
        System.out.println("Fare after 10% off: " + f.calculateFare(10));

        DomesticFlight d = new DomesticFlight(4500);
        System.out.println("Domestic fare: " + d.calculateFare());

        InternationalFlight i = new InternationalFlight(20000);
        System.out.println("International fare: " + i.calculateFare());
    }
}