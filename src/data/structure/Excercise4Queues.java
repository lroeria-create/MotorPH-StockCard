/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package data.structure;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

/**
 *
 * @author HP
 */
public class Excercise4Queues {
    
    public static void main(String[] args) {
        // Initialize a Queue backed by LinkedList to store customer names
        Queue<String> customerQueue = new LinkedList<>();
        Scanner scanner = new Scanner(System.in);
        int choice = 0;

        // Display the interactive menu until the user selects Exit (5)
        while (choice != 5) {
            System.out.println("\n===== Customer Service Queue =====");
            System.out.println("1. Add Customer");
            System.out.println("2. Serve Next Customer");
            System.out.println("3. View Next Customer");
            System.out.println("4. Display Waiting Line");
            System.out.println("5. Exit");
            System.out.print("\nEnter your choice: ");

            choice = scanner.nextInt();
            scanner.nextLine(); // Consume the leftover newline character

            switch (choice) {
                case 1:
                    // Add a customer to the end of the queue using offer()
                    System.out.print("Enter customer name: ");
                    String name = scanner.nextLine();
                    customerQueue.offer(name);
                    System.out.println(name + " has joined the queue.");
                    break;

                case 2:
                    // Serve the next customer using poll() or handle empty queue
                    if (customerQueue.isEmpty()) {
                        System.out.println("The queue is empty. No customers to serve.");
                    } else {
                        String servedCustomer = customerQueue.poll();
                        System.out.println("Serving customer: " + servedCustomer);
                    }
                    break;

                case 3:
                    // View the front customer using peek() without removing them
                    if (customerQueue.isEmpty()) {
                        System.out.println("The queue is empty. No one is waiting.");
                    } else {
                        System.out.println("Next customer in line: " + customerQueue.peek());
                    }
                    break;

                case 4:
                    // Display all customers currently waiting in arrival order
                    if (customerQueue.isEmpty()) {
                        System.out.println("The waiting line is currently empty.");
                    } else {
                        System.out.println("Customers currently waiting: " + customerQueue);
                    }
                    break;

                case 5:
                    // Exit the program
                    System.out.println("Exiting Customer Service Queue. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice. Please enter a number between 1 and 5.");
            }
        }

        scanner.close();
    }
}

