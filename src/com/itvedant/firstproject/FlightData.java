package com.itvedant.firstproject;

public class FlightData {
	public static void main(String[] args) {
		int noOfSeats = 100;
		String airlineName;
		airlineName = "Indigo";
		String source = "Mumbai";
		String destination = "Delhi";
        String flightNumber = "6E101";
        double ticketPrice = 4500.00;

		System.out.println("***Flight Details***");
		System.out.println("Airline Name:"+airlineName);
		System.out.println("From:"+source);
		System.out.println("To:"+destination);
		System.out.println("Available Seats:"+noOfSeats);
        System.out.println("Flight Number:"+flightNumber);
        System.out.println("Ticket Price:"+ticketPrice);

	}
}


