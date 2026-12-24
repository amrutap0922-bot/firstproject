package com.itvedant.flightmodeloop.dao;

public class FlightMain {
    public static void main(String[] args) {
        FlightDAO manager = new FlightDAOImpl();

        manager.addFlight(new DomesticFlight("SR101", "Mumbai", "Delhi", 4500));
        manager.addFlight(new InternationalFlight("SR201", "Mumbai", "Dubai", 15000));

        manager.showAllFlights();
        manager.searchFlight("SR201");
        manager.deleteFlight("SR101");
        manager.showAllFlights();
    }
}