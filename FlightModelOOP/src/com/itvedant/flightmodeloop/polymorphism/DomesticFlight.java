package com.itvedant.flightmodeloop.polymorphism;

public class DomesticFlight extends Flight {
    DomesticFlight(double price) {
        super(price);
        System.out.println("DomesticFlight constructor");
    }

    @Override
    double calculateFare() {
        return price + 500;
    }
}