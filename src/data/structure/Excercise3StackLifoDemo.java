/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package data.structure;

import java.util.Stack;

/**
 *
 * @author HP
 */
public class Excercise3StackLifoDemo {
    
    public static void main(String[] args) {
        // 1. Create a Stack to store strings
        Stack<String> names = new Stack<>();

        // 2. Push elements onto the stack in order
        names.push("Alice");
        names.push("Bob");
        names.push("Charlie");

        // 3. Inspect the top element without removing it
        System.out.println("Top element: " + names.peek());
        System.out.println();

        // 4 & 5. Pop and display all three elements one at a time
        System.out.println("Popped element: " + names.pop());
        System.out.println("Popped element: " + names.pop());
        System.out.println("Popped element: " + names.pop());
        System.out.println();

        // 6. Check and display whether the stack is empty
        System.out.println("Is the stack empty? " + names.isEmpty());
    }
}