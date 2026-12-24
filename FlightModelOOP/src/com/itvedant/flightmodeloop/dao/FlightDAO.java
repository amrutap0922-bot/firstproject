package com.itvedant.flightmodeloop.dao;

public interface FlightDAO {
    void addFlight(Flight flight);
    void showAllFlights();
    void searchFlight(String flightNumber);
    void deleteFlight(String flightNumber);
}