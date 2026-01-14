/**
 *  Java program to use try / catch for Exceptions.
 */

package com.myexceptions;

/**
 *  Main class.
 */
public class Main {

    // Main method to run java program.
    public static void main(String[] args) {

        // Try / catch block.
        try {
            int num = 9;
            int num1 = 0;

            int number = num / num1;

        } catch (ArithmeticException e) {

            // Print the error message
            System.err.println("ArithmeticException" + e.getMessage());

        }
    }
}