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
public class Excercise3StackBalancedParentheses {
    
    // Method to check whether a string of parentheses is balanced
    public static boolean isBalanced(String expression) {
        Stack<Character> stack = new Stack<>();

        for (int i = 0; i < expression.length(); i++) {
            char ch = expression.charAt(i);

            if (ch == '(') {
                // Push opening parenthesis onto the stack
                stack.push(ch);
            } else if (ch == ')') {
                // If stack is empty, there is no matching opening parenthesis
                if (stack.isEmpty()) {
                    return false;
                }
                // Pop the matching opening parenthesis
                stack.pop();
            }
        }

        // If the stack is empty, all opening parentheses were matched
        return stack.isEmpty();
    }

    public static void main(String[] args) {
        String parentheses1 = "((()))";
        String parentheses2 = "(()())";
        String parentheses3 = "(()";
        String parentheses4 = "())";

        System.out.println("parentheses1: " + isBalanced(parentheses1));
        System.out.println("parentheses2: " + isBalanced(parentheses2));
        System.out.println("parentheses3: " + isBalanced(parentheses3));
        System.out.println("parentheses4: " + isBalanced(parentheses4));
    }
}

