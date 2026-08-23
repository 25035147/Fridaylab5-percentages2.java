/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.percentages2.java;

/**
 *
 * @author ZWONAKA
 */
import java.util.Scanner;

public class Percentages2Java {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Step 1: Prompt and read two double values from the user
        System.out.print("Enter first number: ");
        double num1 = input.nextDouble();

        System.out.print("Enter second number: ");
        double num2 = input.nextDouble();

        // Step 2: Call computePercent with original order
        computePercent(num1, num2);

        // Step 3: Call computePercent with reversed order
        computePercent(num2, num1);

        input.close();
    }

    // Method to compute and display the percentage
    public static void computePercent(double first, double second) {
        double percent = (first / second) * 100;
        System.out.println(first + " is " + percent + " percent of " + second);
    }
}
