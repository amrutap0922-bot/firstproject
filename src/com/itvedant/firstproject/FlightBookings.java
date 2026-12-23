package com.itvedant.firstproject;

import java.util.Scanner;

public class FlightBookings {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of passengers: ");
        int count = sc.nextInt();
        sc.nextLine();

        String[] names = new String[count];
        byte[] ages = new byte[count];

        for (int i = 0; i < count; i++) {
            System.out.print("Enter name of passenger " + (i + 1) + ": ");
            names[i] = sc.nextLine();
            System.out.print("Enter age of passenger " + (i + 1) + ": ");
            ages[i] = sc.nextByte();
            sc.nextLine();
        }

        System.out.println("\n*** Passenger Manifest ***");
        for (int i = 0; i < count; i++) {
            System.out.println((i + 1) + ". " + names[i] + " - Age: " + ages[i]);
        }
    }
}