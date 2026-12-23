package com.itvedant.firstproject;

import java.util.Scanner;

public class WhileLoopDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of passengers: ");
        int count = sc.nextInt();
        sc.nextLine(); // clears the leftover Enter

        int i = 1;
        while (i <= count) {
            System.out.print("Enter name of passenger " + i + ": ");
            String name = sc.nextLine();
            System.out.println("Passenger " + i + ": " + name);
            i++;
        }
    }
}