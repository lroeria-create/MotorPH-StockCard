/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package data.structure;

/**
 *
 * @author HP
 */
public class Exercise1.0 {
    public static void main(String[] args) {
        // Declare and initialize the integer array
        int[] numbers = {25, 4, 16, 9, 10};
        int sum = 0;

        // Loop through the array and add each element to sum
        for (int i = 0; i < numbers.length; i++) {
            sum += numbers[i];
        }

        // Display the final result
        System.out.println("The sum of the array elements is: " + sum);
    }
}
