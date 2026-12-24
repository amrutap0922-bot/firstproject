package com.itvedant.flightmodeloop.dao;

public class FlightDAOImpl implements FlightDAO {
    private Flight[] flights = new Flight[10];
    private int index = 0;

    @Override
    public void addFlight(Flight flight) {
        if (index < flights.length) {
            flights[index] = flight;
            index++;
            System.out.println("Added: " + flight.flightNumber);
        } else {
            System.out.println("Storage is full.");
        }
    }

    @Override
    public void showAllFlights() {
        System.out.println("\n*** All Flights ***");
        for (int i = 0; i < index; i++) {
            System.out.println(flights[i]);
        }
    }

    @Override
    public void searchFlight(String flightNumber) {
        System.out.println("\nSearching " + flightNumber);
        for (int i = 0; i < index; i++) {
            if (flights[i].flightNumber.equalsIgnoreCase(flightNumber)) {
                System.out.println(flights[i]);
                return;
            }
        }
        System.out.println("Flight not found.");
    }

    @Override
    public void deleteFlight(String flightNumber) {
        for (int i = 0; i < index; i++) {
            if (flights[i].flightNumber.equalsIgnoreCase(flightNumber)) {
                for (int j = i; j < index - 1; j++) {
                    flights[j] = flights[j + 1]; // shift left
                }
                flights[--index] = null;
                System.out.println("\nDeleted: " + flightNumber);
                return;
            }
        }
        System.out.println("Flight not found.");
    }
}