package com.itvedant.flightmodeloop.collections;

public class Flight {
    String number, source, destination;
    double price;

    Flight(String number, String source, String destination, double price) {
        this.number = number;
        this.source = source;
        this.destination = destination;
        this.price = price;
    }

    @Override
    public String toString() {
        return number + ": " + source + " to " + destination + ", Price: " + price;
    }
}