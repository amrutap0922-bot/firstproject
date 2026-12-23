package com.itvedant.firstproject;

import java.util.Scanner;

public class DoWhileDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int i = 1;
        String choice;
        do {
            System.out.print("Enter name of passenger " + i + ": ");
            String name = sc.nextLine();
            System.out.println("Passenger " + i + ": " + name);
            i++;

            System.out.print("Add another passenger? (yes/no): ");
            choice = sc.nextLine();
        } while (choice.equalsIgnoreCase("yes"));

        System.out.println("Thank you for using SkyReserve!");
    }
}