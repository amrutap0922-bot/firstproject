package com.itvedant.flightmodeloop.dao;

public class DomesticFlight extends Flight {
    DomesticFlight(String flightNumber, String source, String destination, double baseFare) {
        super(flightNumber, source, destination, baseFare);
    }

    @Override
    double calculateFare() {
        System.out.println("Domestic: Base " + baseFare + " + Charges 500");
        return baseFare + 500;
    }
}