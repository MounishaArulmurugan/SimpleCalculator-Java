
package com.calculator;

import java.util.Scanner;

public class Calculator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {

            System.out.print("\nEnter first number: ");
            int num1 = sc.nextInt();

            System.out.print("Enter second number: ");
            int num2 = sc.nextInt();

            System.out.println("\n===== CALCULATOR RESULTS =====");

            System.out.println("Addition: " + (num1 + num2));
            System.out.println("Subtraction: " + (num1 - num2));
            System.out.println("Multiplication: " + (num1 * num2));

            if (num2 != 0) {
                System.out.println("Division: " + (num1 / (double) num2));
                System.out.println("Modulus: " + (num1 % num2));
            } else {
                System.out.println("Division: Cannot divide by zero");
                System.out.println("Modulus: Cannot divide by zero");
            }

            System.out.println("\n1. Continue");
            System.out.println("2. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

        } while (choice == 1);

        System.out.println("Calculator closed. Thank you!");

        sc.close();
    }
}
