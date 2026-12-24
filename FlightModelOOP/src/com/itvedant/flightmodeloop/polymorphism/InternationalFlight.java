package com.itvedant.flightmodeloop.polymorphism;

public class InternationalFlight extends Flight {
    InternationalFlight(double price) {
        super(price);
        System.out.println("InternationalFlight constructor");
    }

    @Override
    double calculateFare() {
        return price + 3000;
    }
}