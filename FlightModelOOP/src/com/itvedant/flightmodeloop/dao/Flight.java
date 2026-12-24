package com.itvedant.flightmodeloop.dao;

public abstract class Flight {
    String flightNumber;
    String source;
    String destination;
    double baseFare;

    Flight(String flightNumber, String source, String destination, double baseFare) {
        this.flightNumber = flightNumber;
        this.source = source;
        this.destination = destination;
        this.baseFare = baseFare;
    }

    abstract double calculateFare();

    @Override
    public String toString() {
        return flightNumber + ": " + source + " to " + destination
                + ", Total Fare: " + calculateFare();
    }
}