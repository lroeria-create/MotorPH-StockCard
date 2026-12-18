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

public class Exercise1.2 {
    public static void main(String[] args) {
        // Declare and initialize an array of five integers
        int[] numbers = {8, 15, 23, 42, 99};
        Scanner scanner = new Scanner(System.in);

        // Prompt the user for a number to search
        System.out.print("Enter a number to search: ");
        int target = scanner.nextInt();

        boolean found = false;

        // Loop through the array to check if the target exists
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] == target) {
                found = true;
                break; // Stop searching once the number is found
            }
        }

        // Display the appropriate message based on the search result
        if (found) {
            System.out.println("The number " + target + " was found in the array.");
        } else {
            System.out.println("The number " + target + " was not found in the array.");
        }

        scanner.close();
    }
}
