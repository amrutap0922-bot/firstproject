package com.itvedant.firstproject;

import java.util.Scanner;

public class SeatBooking {
    static char[][] seats = new char[5][4]; // 5 rows, 4 columns

    static void displaySeats() {
        System.out.println("\nSeats (O = free, X = booked)");
        System.out.println("      1 2 3 4");
        for (int i = 0; i < seats.length; i++) {
            System.out.print("Row " + (i + 1) + " ");
            for (int j = 0; j < seats[i].length; j++) {
                System.out.print(seats[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        for (int i = 0; i < seats.length; i++) {
            for (int j = 0; j < seats[i].length; j++) {
                seats[i][j] = 'O';
            }
        }
        displaySeats();

        System.out.print("\nEnter number of passengers (1-5): ");
        int count = sc.nextInt();
        if (count < 1 || count > 5) {
            System.out.println("Error: Passengers must be between 1 and 5.");
            return;
        }

        int booked = 0;
        while (booked < count) {
            System.out.print("Passenger " + (booked + 1) + " - enter row (1-5) and column (1-4): ");
            int row = sc.nextInt();
            int col = sc.nextInt();

            if (row < 1 || row > 5 || col < 1 || col > 4) {
                System.out.println("Invalid seat. Try again.");
            } else if (seats[row - 1][col - 1] == 'X') {
                System.out.println("Seat already booked. Try again.");
            } else {
                seats[row - 1][col - 1] = 'X';
                booked++;
            }
        }

        System.out.println("\n*** Final Seating ***");
        displaySeats();
    }
}