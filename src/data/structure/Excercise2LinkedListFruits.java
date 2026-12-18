/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package data.structure;

/**
 *
 * @author HP
 */
import java.util.LinkedList;

public class Excercise2LinkedListFruits {
    public static void main(String[] args) {
        // Create and initialize a LinkedList with apple, banana, and cherry
        LinkedList<String> fruits = new LinkedList<>();
        fruits.add("apple");
        fruits.add("banana");
        fruits.add("cherry");

        // Display the original list
        System.out.println("Original List: " + fruits);

        // Insert "orange" at the beginning of the list
        fruits.addFirst("orange");
        System.out.println("\nAfter adding orange: " + fruits);

        // Remove "banana" from the list
        fruits.remove("banana");
        System.out.println("\nAfter removing banana: " + fruits);

        // Retrieve and display the element at index 1 (zero-based indexing)
        String secondFruit = fruits.get(1);
        System.out.println("\nElement at index 1: " + secondFruit);

        // Determine and display the current size of the list
        int listSize = fruits.size();
        System.out.println("\nSize of the list: " + listSize);
    }
}

