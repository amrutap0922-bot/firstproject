package com.itvedant.firstproject;

import java.util.Scanner;

public class ForLoopDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of passengers: ");
        int count = sc.nextInt();
        sc.nextLine(); // clears the leftover Enter

        for (int i = 1; i <= count; i++) {
            System.out.print("Enter name of passenger " + i + ": ");
            String name = sc.nextLine();
            System.out.println("Passenger " + i + ": " + name);
        }
    }
}