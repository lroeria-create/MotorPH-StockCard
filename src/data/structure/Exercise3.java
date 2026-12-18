/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package data.structure;

/**
 *
 * @author HP
 */
import java.util.Scanner;

public class Exercise1.3 {
    public static void main(String[] args) {
        // Declare an integer array that can hold 5 elements
        int[] numbers = new int[5];
        Scanner scanner = new Scanner(System.in);
        int sum = 0;

        // Accept five integers from the user and store them in the array
        for (int i = 0; i < numbers.length; i++) {
            System.out.print("Enter integer " + (i + 1) + ": ");
            numbers[i] = scanner.nextInt();
        }

        // Calculate the sum of all stored elements
        for (int i = 0; i < numbers.length; i++) {
            sum += numbers[i];
        }

        // Display the calculated sum
        System.out.println("\nThe sum of the array elements is: " + sum);

        scanner.close();
    }
}

