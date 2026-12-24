package com.itvedant.flightmodeloop.dao;

public class InternationalFlight extends Flight {
    InternationalFlight(String flightNumber, String source, String destination, double baseFare) {
        super(flightNumber, source, destination, baseFare);
    }

    @Override
    double calculateFare() {
        System.out.println("International: Base " + baseFare + " + Charges 3000");
        return baseFare + 3000;
    }
}