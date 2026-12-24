
package com.itvedant.flightmodeloop.collections;

import java.util.ArrayList;
import java.util.Scanner;

public class FlightData {
    static ArrayList<Flight> flights = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    static String ask(String question) {
        System.out.print(question);
        return sc.nextLine().trim();
    }

    static Flight find(String number) {
        for (Flight f : flights) {
            if (f.number.equalsIgnoreCase(number)) {
                return f;
            }
        }
        return null;
    }

    static void addFlight() {
        String number = ask("Flight number: ");
        String source = ask("Source: ");
        String destination = ask("Destination: ");
        try {
            double price = Double.parseDouble(ask("Price: "));
            flights.add(new Flight(number, source, destination, price));
            System.out.println("Flight added.");
        } catch (NumberFormatException e) {
            System.out.println("Invalid price. Flight not added.");
        }
    }

    static void searchFlight() {
        String source = ask("Source: ");
        String destination = ask("Destination: ");
        boolean found = false;
        for (Flight f : flights) {
            if (f.source.equalsIgnoreCase(source)
                    && f.destination.equalsIgnoreCase(destination)) {
                System.out.println(f);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No flight found.");
        }
    }

    static void updateFlight() {
        Flight f = find(ask("Flight number to update: "));
        if (f == null) {
            System.out.println("Flight not found.");
            return;
        }
        try {
            f.price = Double.parseDouble(ask("New price: "));
            System.out.println("Price updated.");
        } catch (NumberFormatException e) {
            System.out.println("Invalid price.");
        }
    }

    static void deleteFlight() {
        Flight f = find(ask("Flight number to delete: "));
        if (f == null) {
            System.out.println("Flight not found.");
        } else {
            flights.remove(f);
            System.out.println("Flight deleted.");
        }
    }

    public static void main(String[] args) {
        String choice;
        do {
            System.out.println("\n1.Add  2.Search  3.Display  4.Update  5.Delete  6.Exit");
            choice = ask("Enter choice: ");
            switch (choice) {
                case "1": addFlight(); break;
                case "2": searchFlight(); break;
                case "3": flights.forEach(System.out::println); break;
                case "4": updateFlight(); break;
                case "5": deleteFlight(); break;
                case "6": System.out.println("Thank you!"); break;
                default: System.out.println("Invalid choice.");
            }
        } while (!choice.equals("6"));
    }
}